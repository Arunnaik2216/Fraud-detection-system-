package com.arun.fraud;

import com.arun.fraud.entity.User;
import com.arun.fraud.model.Role;
import com.arun.fraud.repository.UserRepository;
import com.arun.fraud.service.UserProfileService;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserProfileServiceTest {

  @Test
  void returnsProfileForTheEmailFromTheToken() {
    UserRepository users = mock(UserRepository.class);
    User arun = new User("arun@example.com", "Arun Naik",
        "bcrypt-hash-not-plain-text", Role.USER, "Kurukshetra");
    when(users.findByEmail("arun@example.com")).thenReturn(Optional.of(arun));

    var profile = new UserProfileService(users).myProfile("arun@example.com");

    assertEquals("arun@example.com", profile.email());
    assertEquals("Arun Naik", profile.fullName());
    assertEquals("USER", profile.role());
    assertEquals("Kurukshetra", profile.homeLocation());
    // UserResponse has no password field at all, so the hash
    // cannot be sent to the frontend by mistake.
  }

  @Test
  void unknownEmailIsRejected() {
    UserRepository users = mock(UserRepository.class);
    when(users.findByEmail("ghost@example.com")).thenReturn(Optional.empty());

    var service = new UserProfileService(users);
    assertThrows(IllegalArgumentException.class,
        () -> service.myProfile("ghost@example.com"));
  }
}
