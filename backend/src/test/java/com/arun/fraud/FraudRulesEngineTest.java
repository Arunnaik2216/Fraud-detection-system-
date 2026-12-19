package com.arun.fraud;
import com.arun.fraud.model.*;
import com.arun.fraud.service.FraudRulesEngine;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class FraudRulesEngineTest {
    private final FraudRulesEngine engine = new FraudRulesEngine();
    @Test void normalTransactionAllowed() {
        var d = engine.evaluate(new TransactionRequest("u1",500,"INR","groceries","Delhi","Delhi","d1",true,1));
        assertEquals("ALLOW", d.decision()); assertTrue(d.riskScore() < 40);
    }
    @Test void highAmountNewDeviceReviewed() {
        var d = engine.evaluate(new TransactionRequest("u1",60000,"INR","electronics","Delhi","Delhi","d9",false,1));
        assertEquals("REVIEW", d.decision());
    }
    @Test void fraudPatternBlocked() {
        var d = engine.evaluate(new TransactionRequest("u1",150000,"INR","crypto","Dubai","Delhi","d9",false,12));
        assertEquals("BLOCK", d.decision()); assertEquals(100, d.riskScore());
    }
    @Test void velocityAloneRaisesRisk() {
        var d = engine.evaluate(new TransactionRequest("u1",1000,"INR","food","Delhi","Delhi","d1",true,11));
        assertTrue(d.riskScore() >= 30);
    }
}
