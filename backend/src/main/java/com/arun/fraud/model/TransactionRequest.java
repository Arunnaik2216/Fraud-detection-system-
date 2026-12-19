package com.arun.fraud.model;
public record TransactionRequest(String userId, double amount, String currency,
    String merchantCategory, String location, String homeLocation,
    String deviceId, boolean knownDevice, int transactionsLastHour) {}
