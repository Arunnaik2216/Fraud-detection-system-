package com.arun.fraud.entity;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="notifications")
public class Notification {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String userEmail; private Long transactionId;
  private String channel = "IN_APP";
  private String message;
  private String status = "UNREAD";
  private Instant createdAt = Instant.now();
  public Notification(){}
  public Notification(String userEmail,Long transactionId,String message){
    this.userEmail=userEmail;this.transactionId=transactionId;this.message=message;}
  public Long getId(){return id;} public String getUserEmail(){return userEmail;}
  public Long getTransactionId(){return transactionId;}
  public String getChannel(){return channel;} public String getMessage(){return message;}
  public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;}
  public void setStatus(String status){this.status=status;}
}
