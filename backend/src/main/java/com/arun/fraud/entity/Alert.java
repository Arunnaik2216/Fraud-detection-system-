package com.arun.fraud.entity;
import jakarta.persistence.*;
import java.time.Instant;
/** Created when a transaction is REVIEW or BLOCK, so an admin can check it. */
@Entity @Table(name="alerts")
public class Alert {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private Long transactionId; private String userEmail; private int riskScore;
  private String status = "OPEN"; // OPEN, APPROVED, BLOCKED
  private String explanation; private Instant createdAt = Instant.now();
  public Alert(){}
  public Alert(Long transactionId,String userEmail,int riskScore,String explanation){
    this.transactionId=transactionId;this.userEmail=userEmail;
    this.riskScore=riskScore;this.explanation=explanation;}
  public Long getId(){return id;} public Long getTransactionId(){return transactionId;}
  public String getUserEmail(){return userEmail;} public int getRiskScore(){return riskScore;}
  public String getStatus(){return status;} public String getExplanation(){return explanation;}
  public Instant getCreatedAt(){return createdAt;}
  public void setStatus(String status){this.status=status;}
}
