package com.arun.fraud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.arun.fraud.service.AlertService;
import org.junit.jupiter.api.Test;

class AlertStatusFilterTest {

  @Test
  void noStatusMeansOpenAlerts() {
    assertEquals("OPEN", AlertService.cleanStatus(null));
    assertEquals("OPEN", AlertService.cleanStatus(""));
    assertEquals("OPEN", AlertService.cleanStatus("   "));
  }

  @Test
  void validStatusesAreAccepted() {
    assertEquals("OPEN", AlertService.cleanStatus("OPEN"));
    assertEquals("APPROVED", AlertService.cleanStatus("APPROVED"));
    assertEquals("BLOCKED", AlertService.cleanStatus("BLOCKED"));
  }

  @Test
  void smallLettersAndSpacesAreCleaned() {
    assertEquals("APPROVED", AlertService.cleanStatus(" approved "));
  }

  @Test
  void wrongStatusIsRejected() {
    assertThrows(IllegalArgumentException.class,
        () -> AlertService.cleanStatus("PENDING"));
  }
}
