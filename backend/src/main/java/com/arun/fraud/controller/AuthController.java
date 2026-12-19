package com.arun.fraud.controller;
import com.arun.fraud.dto.*;
import com.arun.fraud.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") @CrossOrigin(origins="http://localhost:4200")
public class AuthController {
  private final AuthService auth;
  public AuthController(AuthService auth){this.auth=auth;}
  @PostMapping("/register") public ResponseEntity<LoginResponse> register(@Valid @RequestBody RegisterRequest r){
    return ResponseEntity.status(HttpStatus.CREATED).body(auth.register(r)); }
  @PostMapping("/login") public LoginResponse login(@Valid @RequestBody LoginRequest r){ return auth.login(r); }
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<String> bad(IllegalArgumentException e){
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); }
}
