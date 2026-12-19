package com.arun.fraud.entity;
import com.arun.fraud.model.Role;
import jakarta.persistence.*;
import java.time.Instant;
/** A registered user. Password is stored only as a BCrypt hash, never plain text. */
@Entity @Table(name="users")
public class User {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(unique=true,nullable=false) private String email;
  private String fullName;
  @Column(nullable=false) private String passwordHash;
  @Enumerated(EnumType.STRING) private Role role = Role.USER;
  private String homeLocation;
  private Instant createdAt = Instant.now();
  public User(){}
  public User(String email,String fullName,String passwordHash,Role role,String homeLocation){
    this.email=email;this.fullName=fullName;this.passwordHash=passwordHash;this.role=role;this.homeLocation=homeLocation;}
  public Long getId(){return id;} public String getEmail(){return email;}
  public String getFullName(){return fullName;} public String getPasswordHash(){return passwordHash;}
  public Role getRole(){return role;} public String getHomeLocation(){return homeLocation;}
  public Instant getCreatedAt(){return createdAt;}
}
