package com.arun.fraud.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

// Admin review action: only APPROVE or BLOCK are allowed.
public record AlertReviewRequest(
    @NotBlank(message = "action is required")
    @Pattern(regexp = "APPROVE|BLOCK", message = "action must be APPROVE or BLOCK")
    String action) {}
