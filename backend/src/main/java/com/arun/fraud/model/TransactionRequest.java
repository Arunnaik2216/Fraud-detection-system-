package com.arun.fraud.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

// A payment check request. Validation rejects bad input early,
// before it reaches the fraud rules engine.
public record TransactionRequest(
    @NotBlank(message = "userId is required") String userId,
    @Positive(message = "amount must be greater than 0") double amount,
    @NotBlank(message = "currency is required") String currency,
    String merchantCategory,
    String location,
    String homeLocation,
    String deviceId,
    boolean knownDevice,
    @Min(value = 0, message = "transactionsLastHour cannot be negative")
    int transactionsLastHour) {}
