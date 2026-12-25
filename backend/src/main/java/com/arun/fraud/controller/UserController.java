package com.arun.fraud.controller;

import com.arun.fraud.dto.UserResponse;
import com.arun.fraud.service.UserProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
  private final UserProfileService service;

  public UserController(UserProfileService service) {
    this.service = service;
  }

  // GET /api/users/me  (Bearer token needed, see SecurityConfig:
  // only /api/auth/** is open, everything else needs a logged-in user)
  // Authentication.getName() is the email JwtAuthenticationFilter
  // read from the token, so a user can only ever see their own profile.
  @GetMapping("/me")
  public UserResponse me(Authentication authentication) {
    return service.myProfile(authentication.getName());
  }
}
