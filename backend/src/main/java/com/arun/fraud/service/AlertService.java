package com.arun.fraud.service;
import com.arun.fraud.dto.*;
import com.arun.fraud.entity.Alert;
import com.arun.fraud.repository.AlertRepository;
import org.springframework.stereotype.Service;
/** Admin side: see open alerts, approve or block them. */
@Service
public class AlertService {
  private final AlertRepository alerts;
  public AlertService(AlertRepository alerts){this.alerts=alerts;}
  // Open alerts, one page at a time, newest first (ADMIN only API).
  public PagedResponse<AlertResponse> open(int page,int size){
    return PagedResponse.from(alerts
      .findByStatusOrderByCreatedAtDesc("OPEN",PagedResponse.pageable(page,size))
      .map(AlertService::toResponse)); }
  public AlertResponse review(Long id,AlertReviewRequest r){
    Alert a=alerts.findById(id).orElseThrow(()->new IllegalArgumentException("Alert not found"));
    a.setStatus("APPROVE".equalsIgnoreCase(r.action())?"APPROVED":"BLOCKED");
    return toResponse(alerts.save(a)); }
  static AlertResponse toResponse(Alert a){
    return new AlertResponse(a.getId(),a.getTransactionId(),a.getUserEmail(),a.getRiskScore(),
      a.getStatus(),a.getExplanation(),String.valueOf(a.getCreatedAt())); }
}
