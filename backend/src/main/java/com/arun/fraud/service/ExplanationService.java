package com.arun.fraud.service;
import com.arun.fraud.model.FraudDecision;
import org.springframework.stereotype.Service;
/**
 * Explains a fraud decision in simple human words.
 * This is the GenAI-style explanation layer: today it builds the explanation
 * from the rule reasons (no API key needed). Later an LLM call can replace
 * the inside of this method without changing any API.
 */
@Service
public class ExplanationService {
  public String explain(FraudDecision d, double amount, String currency){
    String joined=String.join(", ",d.reasons());
    return switch(d.decision()){
      case "BLOCK" -> "We blocked this "+currency+" "+amount+" payment because it looks risky (score "
        +d.riskScore()+"/100): "+joined+". Please contact your bank if this was really you.";
      case "REVIEW" -> "This "+currency+" "+amount+" payment needs a quick manual check (score "
        +d.riskScore()+"/100): "+joined+".";
      default -> "This payment looks normal (score "+d.riskScore()+"/100). No fraud signals found.";
    };
  }
}
