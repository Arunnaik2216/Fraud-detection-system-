package com.arun.fraud.model;
import java.util.List;
public record FraudDecision(int riskScore, String decision, List<String> reasons) {}
