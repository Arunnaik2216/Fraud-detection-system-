package com.arun.fraud.dto;

// One simple error shape for every API, so the frontend
// always knows where to read the message from.
public record ApiError(int status, String error, String message) {}
