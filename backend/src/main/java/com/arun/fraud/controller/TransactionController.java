package com.arun.fraud.controller;

import com.arun.fraud.dto.DashboardStats;
import com.arun.fraud.dto.PagedResponse;
import com.arun.fraud.dto.TransactionResponse;
import com.arun.fraud.model.TransactionRequest;
import com.arun.fraud.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:4200")
public class TransactionController {

  private final TransactionService service;

  public TransactionController(TransactionService service) {
    this.service = service;
  }

  @PostMapping("/check")
  public TransactionResponse check(@Valid @RequestBody TransactionRequest request) {
    return service.process(request);
  }

  @GetMapping
  public PagedResponse<TransactionResponse> recent(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size,
      @RequestParam(required = false) String decision) {
    return service.recent(page, size, decision);
  }

  @GetMapping("/stats")
  public DashboardStats stats() {
    return service.stats();
  }

  @GetMapping("/health")
  public String health() {
    return "OK";
  }
}
