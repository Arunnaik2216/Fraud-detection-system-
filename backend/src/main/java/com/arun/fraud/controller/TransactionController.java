package com.arun.fraud.controller;
import com.arun.fraud.dto.*;
import com.arun.fraud.model.TransactionRequest;
import com.arun.fraud.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/transactions") @CrossOrigin(origins="http://localhost:4200")
public class TransactionController {
  private final TransactionService service;
  public TransactionController(TransactionService service){this.service=service;}
  /** Check a payment: returns risk score, decision and simple explanation. */
  @PostMapping("/check") public TransactionResponse check(@Valid @RequestBody TransactionRequest r){
    return service.process(r); }
  @GetMapping public List<TransactionResponse> recent(){ return service.recent(); }
  @GetMapping("/stats") public DashboardStats stats(){ return service.stats(); }
  @GetMapping("/health") public String health(){ return "OK"; }
}
