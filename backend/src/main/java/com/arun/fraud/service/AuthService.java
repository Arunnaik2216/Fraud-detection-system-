package com.arun.fraud.service;
import com.arun.fraud.dto.*;
import com.arun.fraud.entity.User;
import com.arun.fraud.model.Role;
import com.arun.fraud.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
/** Register and login. Passwords are hashed with BCrypt before saving. */
@Service
public class AuthService {
  private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
  public AuthService(UserRepository users, PasswordEncoder encoder, JwtService jwt){
    this.users=users; this.encoder=encoder; this.jwt=jwt; }
  public LoginResponse register(RegisterRequest r){
    if(users.existsByEmail(r.email())) throw new IllegalArgumentException("Email already registered");
    User u=new User(r.email(),r.fullName(),encoder.encode(r.password()),Role.USER,r.homeLocation());
    users.save(u);
    return new LoginResponse(jwt.generateToken(u.getEmail(),u.getRole().name()),"Bearer",toResponse(u));
  }
  public LoginResponse login(LoginRequest r){
    User u=users.findByEmail(r.email())
      .orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
    if(!encoder.matches(r.password(),u.getPasswordHash()))
      throw new IllegalArgumentException("Invalid email or password");
    return new LoginResponse(jwt.generateToken(u.getEmail(),u.getRole().name()),"Bearer",toResponse(u));
  }
  static UserResponse toResponse(User u){
    return new UserResponse(u.getId(),u.getEmail(),u.getFullName(),u.getRole().name(),u.getHomeLocation());
  }
}
