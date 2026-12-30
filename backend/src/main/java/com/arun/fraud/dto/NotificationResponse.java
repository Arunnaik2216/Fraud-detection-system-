package com.arun.fraud.dto;

public record NotificationResponse(Long id,Long transactionId,String channel,
    String message,String status,String createdAt) {}
