package com.arun.fraud.service;
import com.arun.fraud.model.*;
import java.util.*;
/** Explainable rules engine: each rule adds points, total capped at 100. */
public class FraudRulesEngine {
    public FraudDecision evaluate(TransactionRequest t) {
        int score = 0; List<String> reasons = new ArrayList<>();
        if (t.amount() >= 100000) { score += 40; reasons.add("Very high amount"); }
        else if (t.amount() >= 50000) { score += 25; reasons.add("High amount"); }
        else if (t.amount() >= 20000) { score += 10; reasons.add("Above-average amount"); }
        if (t.transactionsLastHour() >= 10) { score += 30; reasons.add("High velocity: many transactions in 1 hour"); }
        else if (t.transactionsLastHour() >= 5) { score += 15; reasons.add("Elevated velocity"); }
        if (t.location() != null && !t.location().equalsIgnoreCase(t.homeLocation())) {
            score += 20; reasons.add("Unusual location: " + t.location());
        }
        if (!t.knownDevice()) { score += 15; reasons.add("New / unknown device"); }
        if (Set.of("crypto","gift_cards","wire_transfer").contains(
                t.merchantCategory() == null ? "" : t.merchantCategory().toLowerCase())) {
            score += 15; reasons.add("High-risk merchant category");
        }
        score = Math.min(score, 100);
        String decision = score >= 70 ? "BLOCK" : score >= 40 ? "REVIEW" : "ALLOW";
        if (reasons.isEmpty()) reasons.add("No fraud signals");
        return new FraudDecision(score, decision, reasons);
    }
}
