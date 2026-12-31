package com.arun.fraud.service;

import com.arun.fraud.dto.DashboardStats;
import com.arun.fraud.dto.PagedResponse;
import com.arun.fraud.dto.TransactionResponse;
import com.arun.fraud.entity.Alert;
import com.arun.fraud.entity.Transaction;
import com.arun.fraud.model.FraudDecision;
import com.arun.fraud.model.TransactionRequest;
import com.arun.fraud.repository.AlertRepository;
import com.arun.fraud.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

  private final FraudRulesEngine engine = new FraudRulesEngine();
  private final TransactionRepository transactions;
  private final AlertRepository alerts;
  private final VelocityService velocity;
  private final ExplanationService explainer;
  private final NotificationService notifications;

  public TransactionService(TransactionRepository transactions, AlertRepository alerts,
      VelocityService velocity, ExplanationService explainer,
      NotificationService notifications) {
    this.transactions = transactions;
    this.alerts = alerts;
    this.velocity = velocity;
    this.explainer = explainer;
    this.notifications = notifications;
  }

  public TransactionResponse process(TransactionRequest request) {
    int lastHour = Math.max(request.transactionsLastHour(),
        velocity.recordAndCount(request.userId()));
    TransactionRequest enriched = new TransactionRequest(
        request.userId(), request.amount(), request.currency(),
        request.merchantCategory(), request.location(), request.homeLocation(),
        request.deviceId(), request.knownDevice(), lastHour);
    FraudDecision decision = engine.evaluate(enriched);
    String explanation = explainer.explain(decision, request.amount(), request.currency());
    Transaction saved = transactions.save(new Transaction(
        request.userId(), request.amount(), request.currency(),
        request.merchantCategory(), request.location(), request.deviceId(),
        decision.riskScore(), decision.decision(),
        String.join("; ", decision.reasons())));
    if (!decision.decision().equals("ALLOW")) {
      alerts.save(new Alert(saved.getId(), request.userId(),
          decision.riskScore(), explanation));
    }
    if (decision.decision().equals("BLOCK")) {
      notifications.notifyBlocked(request.userId(), saved.getId(),
          request.amount(), request.currency(), explanation);
    }
    return toResponse(saved, explanation);
  }

  public PagedResponse<TransactionResponse> recent(int page, int size, String decision) {
    String cleanDecision = cleanDecision(decision);
    Page<Transaction> result;
    if (cleanDecision == null) {
      result = transactions.findAllByOrderByCreatedAtDesc(
          PagedResponse.pageable(page, size));
    } else {
      result = transactions.findByDecisionOrderByCreatedAtDesc(
          cleanDecision, PagedResponse.pageable(page, size));
    }
    return PagedResponse.from(result.map(transaction -> toResponse(transaction, "")));
  }

  public static String cleanDecision(String decision) {
    if (decision == null || decision.isBlank()) {
      return null;
    }
    String clean = decision.trim().toUpperCase();
    if (clean.equals("ALLOW") || clean.equals("REVIEW") || clean.equals("BLOCK")) {
      return clean;
    }
    throw new IllegalArgumentException("decision must be ALLOW, REVIEW or BLOCK");
  }

  public DashboardStats stats() {
    return new DashboardStats(
        transactions.count(),
        transactions.countByDecision("ALLOW"),
        transactions.countByDecision("REVIEW"),
        transactions.countByDecision("BLOCK"),
        alerts.countByStatus("OPEN"));
  }

  static TransactionResponse toResponse(Transaction transaction, String explanation) {
    return new TransactionResponse(
        transaction.getId(), transaction.getUserEmail(), transaction.getAmount(),
        transaction.getCurrency(), transaction.getMerchantCategory(),
        transaction.getLocation(), transaction.getRiskScore(),
        transaction.getDecision(), transaction.getReasons(), explanation,
        String.valueOf(transaction.getCreatedAt()));
  }
}
