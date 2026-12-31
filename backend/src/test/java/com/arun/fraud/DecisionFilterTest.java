package com.arun.fraud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.arun.fraud.service.TransactionService;
import org.junit.jupiter.api.Test;

class DecisionFilterTest {

  @Test
  void noDecisionMeansShowAll() {
    assertNull(TransactionService.cleanDecision(null));
    assertNull(TransactionService.cleanDecision(""));
    assertNull(TransactionService.cleanDecision("   "));
  }

  @Test
  void validDecisionsAreAccepted() {
    assertEquals("ALLOW", TransactionService.cleanDecision("ALLOW"));
    assertEquals("REVIEW", TransactionService.cleanDecision("REVIEW"));
    assertEquals("BLOCK", TransactionService.cleanDecision("BLOCK"));
  }

  @Test
  void smallLettersAndSpacesAreCleaned() {
    assertEquals("BLOCK", TransactionService.cleanDecision(" block "));
  }

  @Test
  void wrongDecisionIsRejected() {
    assertThrows(IllegalArgumentException.class,
        () -> TransactionService.cleanDecision("PENDING"));
  }
}
