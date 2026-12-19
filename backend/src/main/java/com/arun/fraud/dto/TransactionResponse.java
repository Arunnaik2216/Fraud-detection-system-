package com.arun.fraud.dto;
public record TransactionResponse(Long id,String userEmail,double amount,String currency,String merchantCategory,String location,int riskScore,String decision,String reasons,String explanation,String createdAt) {}
