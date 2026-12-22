package com.arun.fraud.controller;
import com.arun.fraud.dto.*;
import com.arun.fraud.service.AlertService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/alerts") @CrossOrigin(origins="http://localhost:4200")
public class AlertController {
  private final AlertService service;
  public AlertController(AlertService service){this.service=service;}
  @GetMapping public List<AlertResponse> open(){ return service.open(); }
  @PostMapping("/{id}/review") public AlertResponse review(@PathVariable Long id,
      @Valid @RequestBody AlertReviewRequest r){ return service.review(id,r); }
}
