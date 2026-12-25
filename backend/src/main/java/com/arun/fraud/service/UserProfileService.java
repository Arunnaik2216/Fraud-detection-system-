package com.arun.fraud.service;

import com.arun.fraud.dto.UserResponse;
import com.arun.fraud.repository.UserRepository;
import org.springframework.stereotype.Service;

/**
 * User/Profile service: who am I?
 *
 * The email comes from the JWT (see JwtAuthenticationFilter), never
 * from the URL. So there is no /api/users/{id} that a user could
 * change to read someone else's profile. This is a common interview
 * point: trusting an id from the client is called IDOR
 * (Insecure Direct Object Reference).
 *
 * We return UserResponse, not the User entity, so the password
 * hash can never leak in the reply.
 */
@Service
public class UserProfileService {
  private final UserRepository users;

  public UserProfileService(UserRepository users) {
    this.users = users;
  }

  public UserResponse myProfile(String emailFromToken) {
    var user = users.findByEmail(emailFromToken)
        .orElseThrow(() -> new IllegalArgumentException("User not found"));
    return AuthService.toResponse(user);
  }
}
