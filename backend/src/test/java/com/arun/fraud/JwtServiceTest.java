package com.arun.fraud;
import com.arun.fraud.service.JwtService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class JwtServiceTest {
  private final JwtService jwt=new JwtService("test-secret-key-at-least-32-characters-long",60000);
  @Test void tokenRoundTrip(){
    String token=jwt.generateToken("arun@example.com","USER");
    assertTrue(jwt.isValid(token));
    assertEquals("arun@example.com",jwt.extractEmail(token));
    assertEquals("USER",jwt.extractRole(token)); }
  @Test void badTokenRejected(){ assertFalse(jwt.isValid("not-a-token")); }
}
