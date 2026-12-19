package com.arun.fraud;
import com.arun.fraud.model.FraudDecision;
import com.arun.fraud.service.ExplanationService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class ExplanationServiceTest {
  private final ExplanationService e=new ExplanationService();
  @Test void blockExplanationMentionsReasons(){
    String s=e.explain(new FraudDecision(85,"BLOCK",List.of("Very high amount","New / unknown device")),150000,"INR");
    assertTrue(s.contains("blocked")); assertTrue(s.contains("Very high amount")); }
  @Test void allowExplanationIsCalm(){
    String s=e.explain(new FraudDecision(0,"ALLOW",List.of("No fraud signals")),500,"INR");
    assertTrue(s.contains("normal")); }
}
