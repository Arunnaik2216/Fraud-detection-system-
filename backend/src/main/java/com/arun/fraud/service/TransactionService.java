package com.arun.fraud.service;
import com.arun.fraud.dto.*;
import com.arun.fraud.entity.*;
import com.arun.fraud.model.*;
import com.arun.fraud.repository.*;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
  private final FraudRulesEngine engine=new FraudRulesEngine();
  private final TransactionRepository transactions;
  private final AlertRepository alerts;
  private final VelocityService velocity;
  private final ExplanationService explainer;
  private final NotificationService notifications;
  public TransactionService(TransactionRepository t,AlertRepository a,
      VelocityService v,ExplanationService e,NotificationService n){
    this.transactions=t;this.alerts=a;this.velocity=v;this.explainer=e;this.notifications=n;}
  public TransactionResponse process(TransactionRequest r){
    int lastHour=Math.max(r.transactionsLastHour(),velocity.recordAndCount(r.userId()));
    TransactionRequest enriched=new TransactionRequest(r.userId(),r.amount(),r.currency(),
      r.merchantCategory(),r.location(),r.homeLocation(),r.deviceId(),r.knownDevice(),lastHour);
    FraudDecision d=engine.evaluate(enriched);
    String explanation=explainer.explain(d,r.amount(),r.currency());
    Transaction saved=transactions.save(new Transaction(r.userId(),r.amount(),r.currency(),
      r.merchantCategory(),r.location(),r.deviceId(),d.riskScore(),d.decision(),
      String.join("; ",d.reasons())));
    if(!d.decision().equals("ALLOW"))
      alerts.save(new Alert(saved.getId(),r.userId(),d.riskScore(),explanation));

    if(d.decision().equals("BLOCK"))
      notifications.notifyBlocked(r.userId(),saved.getId(),r.amount(),r.currency(),explanation);
    return toResponse(saved,explanation);
  }

  public PagedResponse<TransactionResponse> recent(int page,int size){
    return PagedResponse.from(transactions
      .findAllByOrderByCreatedAtDesc(PagedResponse.pageable(page,size))
      .map(t->toResponse(t,""))); }
  public DashboardStats stats(){
    return new DashboardStats(transactions.count(),
      transactions.countByDecision("ALLOW"),transactions.countByDecision("REVIEW"),
      transactions.countByDecision("BLOCK"),alerts.countByStatus("OPEN")); }
  static TransactionResponse toResponse(Transaction t,String explanation){
    return new TransactionResponse(t.getId(),t.getUserEmail(),t.getAmount(),t.getCurrency(),
      t.getMerchantCategory(),t.getLocation(),t.getRiskScore(),t.getDecision(),
      t.getReasons(),explanation,String.valueOf(t.getCreatedAt())); }
}
