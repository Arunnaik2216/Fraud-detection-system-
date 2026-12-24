package com.arun.fraud.controller;
import com.arun.fraud.dto.*;
import com.arun.fraud.service.AlertService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/alerts") @CrossOrigin(origins="http://localhost:4200")
public class AlertController {
  private final AlertService service;
  public AlertController(AlertService service){this.service=service;}
  // GET /api/alerts?page=0&size=20  (ADMIN only, see SecurityConfig)
  @GetMapping public PagedResponse<AlertResponse> open(
      @RequestParam(defaultValue="0") int page,
      @RequestParam(defaultValue="20") int size){ return service.open(page,size); }
  @PostMapping("/{id}/review") public AlertResponse review(@PathVariable Long id,
      @Valid @RequestBody AlertReviewRequest r){ return service.review(id,r); }
}
