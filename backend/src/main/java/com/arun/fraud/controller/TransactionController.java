package com.arun.fraud.controller;
import com.arun.fraud.model.*;
import com.arun.fraud.service.FraudRulesEngine;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:4200")
public class TransactionController {
    private final FraudRulesEngine engine = new FraudRulesEngine();
    @PostMapping("/check")
    public FraudDecision check(@RequestBody TransactionRequest request) {
        return engine.evaluate(request);
    }
    @GetMapping("/health")
    public String health() { return "OK"; }
}
