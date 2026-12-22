package com.arun.fraud.exception;

import com.arun.fraud.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Catches errors from all controllers in one place.
// Before this, only AuthController handled its own errors,
// so other APIs returned Spring's default error format.
@RestControllerAdvice
public class GlobalExceptionHandler {

  // Business rule errors, e.g. "Email already registered".
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ApiError> handleBadRequest(IllegalArgumentException e) {
    return build(HttpStatus.BAD_REQUEST, e.getMessage());
  }

  // Validation errors from @Valid DTOs, e.g. a blank email.
  // We send the first field message so the user sees one clear reason.
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException e) {
    String message = e.getBindingResult().getFieldErrors().stream()
        .findFirst()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .orElse("Invalid request");
    return build(HttpStatus.BAD_REQUEST, message);
  }

  // Anything unexpected: do not leak stack traces or internal details.
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleUnexpected(Exception e) {
    return build(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong, please try again");
  }

  private ResponseEntity<ApiError> build(HttpStatus status, String message) {
    ApiError body = new ApiError(status.value(), status.getReasonPhrase(), message);
    return ResponseEntity.status(status).body(body);
  }
}
