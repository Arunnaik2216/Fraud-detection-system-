package com.arun.fraud.dto;
public record LoginResponse(String token, String tokenType, UserResponse user) {}
