package com.arun.fraud.dto;
import jakarta.validation.constraints.*;
public record RegisterRequest(
  @NotBlank @Email String email,
  @NotBlank String fullName,
  @NotBlank @Size(min=8,message="Password must be at least 8 characters") String password,
  String homeLocation) {}
