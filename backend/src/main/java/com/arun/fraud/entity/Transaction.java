package com.arun.fraud.entity;
import jakarta.persistence.*;
import java.time.Instant;
/** One payment attempt and the fraud decision taken on it. */
@Entity @Table(name="transactions")
public class Transaction {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String userEmail; private double amount; private String currency;
  private String merchantCategory; private String location; private String deviceId;
  private int riskScore; private String decision; private String reasons;
  private Instant createdAt = Instant.now();
  public Transaction(){}
  public Transaction(String userEmail,double amount,String currency,String merchantCategory,
      String location,String deviceId,int riskScore,String decision,String reasons){
    this.userEmail=userEmail;this.amount=amount;this.currency=currency;
    this.merchantCategory=merchantCategory;this.location=location;this.deviceId=deviceId;
    this.riskScore=riskScore;this.decision=decision;this.reasons=reasons;}
  public Long getId(){return id;} public String getUserEmail(){return userEmail;}
  public double getAmount(){return amount;} public String getCurrency(){return currency;}
  public String getMerchantCategory(){return merchantCategory;} public String getLocation(){return location;}
  public int getRiskScore(){return riskScore;} public String getDecision(){return decision;}
  public String getReasons(){return reasons;} public Instant getCreatedAt(){return createdAt;}
}
