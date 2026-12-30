package com.arun.fraud;
import com.arun.fraud.entity.Notification;
import com.arun.fraud.repository.NotificationRepository;
import com.arun.fraud.service.NotificationService;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class NotificationServiceTest {

  @Test
  void blockedPaymentCreatesUnreadMessageForThatUser() {
    NotificationRepository repo = mock(NotificationRepository.class);
    when(repo.save(any(Notification.class))).thenAnswer(i -> i.getArgument(0));
    var service = new NotificationService(repo);

    var saved = service.notifyBlocked("arun@example.com", 7L, 50000, "INR",
        "We blocked this payment because the amount is very high.");

    assertEquals("UNREAD", saved.status());
    assertEquals("IN_APP", saved.channel());
    assertTrue(saved.message().contains("50000"));
    assertTrue(saved.message().contains("blocked for your safety"));
  }

  @Test
  void userCannotMarkAnotherUsersNotificationAsRead() {
    NotificationRepository repo = mock(NotificationRepository.class);

    when(repo.findByIdAndUserEmail(1L, "other@example.com"))
        .thenReturn(Optional.empty());
    var service = new NotificationService(repo);
    assertThrows(IllegalArgumentException.class,
        () -> service.markRead("other@example.com", 1L));
  }

  @Test
  void myNotificationsReturnsOnlySavedList() {
    NotificationRepository repo = mock(NotificationRepository.class);
    when(repo.findTop20ByUserEmailOrderByCreatedAtDesc("arun@example.com"))
        .thenReturn(List.of(new Notification("arun@example.com", 7L, "hello")));
    var list = new NotificationService(repo).myNotifications("arun@example.com");
    assertEquals(1, list.size());
    assertEquals("hello", list.get(0).message());
  }
}
