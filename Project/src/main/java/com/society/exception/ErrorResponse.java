package com.society.exception;

// CONCEPT: Error details record - captures a concise error message and its HTTP status.
public record ErrorResponse(String message, int status) {
}
