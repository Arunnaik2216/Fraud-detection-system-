package com.arun.fraud.controller;
import com.arun.fraud.dto.NotificationResponse;
import com.arun.fraud.service.NotificationService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins="http://localhost:4200")
public class NotificationController {
  private final NotificationService service;
  public NotificationController(NotificationService s){ this.service=s; }

  @GetMapping("/me")
  public List<NotificationResponse> mine(Authentication auth){
    return service.myNotifications(auth.getName());
  }

  @PostMapping("/{id}/read")
  public NotificationResponse markRead(Authentication auth,@PathVariable Long id){
    return service.markRead(auth.getName(),id);
  }
}
