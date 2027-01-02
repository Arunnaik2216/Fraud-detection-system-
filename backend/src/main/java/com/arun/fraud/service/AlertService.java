package com.arun.fraud.service;

import com.arun.fraud.dto.AlertResponse;
import com.arun.fraud.dto.AlertReviewRequest;
import com.arun.fraud.dto.PagedResponse;
import com.arun.fraud.entity.Alert;
import com.arun.fraud.repository.AlertRepository;
import org.springframework.stereotype.Service;

@Service
public class AlertService {

  private final AlertRepository alerts;

  public AlertService(AlertRepository alerts) {
    this.alerts = alerts;
  }

  public PagedResponse<AlertResponse> list(int page, int size, String status) {
    String cleanStatus = cleanStatus(status);
    return PagedResponse.from(alerts
        .findByStatusOrderByCreatedAtDesc(cleanStatus, PagedResponse.pageable(page, size))
        .map(AlertService::toResponse));
  }

  public static String cleanStatus(String status) {
    if (status == null || status.isBlank()) {
      return "OPEN";
    }
    String clean = status.trim().toUpperCase();
    if (clean.equals("OPEN") || clean.equals("APPROVED") || clean.equals("BLOCKED")) {
      return clean;
    }
    throw new IllegalArgumentException("status must be OPEN, APPROVED or BLOCKED");
  }

  public AlertResponse review(Long id, AlertReviewRequest request) {
    Alert alert = alerts.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Alert not found"));
    alert.setStatus("APPROVE".equalsIgnoreCase(request.action()) ? "APPROVED" : "BLOCKED");
    return toResponse(alerts.save(alert));
  }

  static AlertResponse toResponse(Alert alert) {
    return new AlertResponse(
        alert.getId(), alert.getTransactionId(), alert.getUserEmail(),
        alert.getRiskScore(), alert.getStatus(), alert.getExplanation(),
        String.valueOf(alert.getCreatedAt()));
  }
}
