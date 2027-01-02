package com.arun.fraud.controller;

import com.arun.fraud.dto.AlertResponse;
import com.arun.fraud.dto.AlertReviewRequest;
import com.arun.fraud.dto.PagedResponse;
import com.arun.fraud.service.AlertService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/alerts")
@CrossOrigin(origins = "http://localhost:4200")
public class AlertController {

  private final AlertService service;

  public AlertController(AlertService service) {
    this.service = service;
  }

  @GetMapping
  public PagedResponse<AlertResponse> list(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size,
      @RequestParam(required = false) String status) {
    return service.list(page, size, status);
  }

  @PostMapping("/{id}/review")
  public AlertResponse review(@PathVariable Long id,
      @Valid @RequestBody AlertReviewRequest request) {
    return service.review(id, request);
  }
}
