package com.arun.fraud.service;
import com.arun.fraud.dto.NotificationResponse;
import com.arun.fraud.entity.Notification;
import com.arun.fraud.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService {
  private final NotificationRepository notifications;
  public NotificationService(NotificationRepository n){ this.notifications=n; }

  public NotificationResponse notifyBlocked(String userEmail,Long transactionId,
      double amount,String currency,String explanation){
    String message="Your payment of "+amount+" "+currency
        +" was blocked for your safety. "+explanation;
    return toResponse(notifications.save(new Notification(userEmail,transactionId,message)));
  }

  public List<NotificationResponse> myNotifications(String userEmail){
    return notifications.findTop20ByUserEmailOrderByCreatedAtDesc(userEmail)
        .stream().map(NotificationService::toResponse).toList();
  }

  public NotificationResponse markRead(String userEmail,Long id){
    Notification n=notifications.findByIdAndUserEmail(id,userEmail)
        .orElseThrow(()->new IllegalArgumentException("Notification not found"));
    n.setStatus("READ");
    return toResponse(notifications.save(n));
  }

  static NotificationResponse toResponse(Notification n){
    return new NotificationResponse(n.getId(),n.getTransactionId(),n.getChannel(),
        n.getMessage(),n.getStatus(),String.valueOf(n.getCreatedAt()));
  }
}
