package com.arun.fraud;

import com.arun.fraud.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {
  private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

  @Test
  void badRequestKeepsTheMessage() {
    var response = handler.handleBadRequest(
        new IllegalArgumentException("Email already registered"));
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(400, response.getBody().status());
    assertEquals("Email already registered", response.getBody().message());
  }

  @Test
  void unexpectedErrorDoesNotLeakDetails() {
    var response = handler.handleUnexpected(new RuntimeException("db password is xyz"));
    assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    assertNotNull(response.getBody());
    assertFalse(response.getBody().message().contains("xyz"));
  }
}
