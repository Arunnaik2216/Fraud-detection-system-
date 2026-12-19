package com.arun.fraud.dto;
public record AlertResponse(Long id,Long transactionId,String userEmail,int riskScore,String status,String explanation,String createdAt) {}
