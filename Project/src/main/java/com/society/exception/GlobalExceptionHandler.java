package com.society.exception;

import com.society.common.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// CONCEPT: Central API exception mapping - converts application and validation failures into consistent HTTP responses.
@RestControllerAdvice
public class GlobalExceptionHandler {

	// CONCEPT: Missing resource mapping - returns a not-found response for absent domain resources.
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException exception) {
		return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
	}

	// CONCEPT: Duplicate resource mapping - returns a conflict response when a resource already exists.
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ApiResponse<Object>> handleDuplicateResource(DuplicateResourceException exception) {
		return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
	}

	@ExceptionHandler(InvalidRequestException.class)
	public ResponseEntity<ApiResponse<Object>> handleInvalidRequest(InvalidRequestException exception) {
		return buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolation(
			DataIntegrityViolationException exception) {
		return buildResponse(HttpStatus.CONFLICT,
				"The requested change conflicts with existing related data or a unique value.");
	}

	// CONCEPT: Booking conflict mapping - returns a conflict response for checked booking failures.
	@ExceptionHandler(BookingConflictException.class)
	public ResponseEntity<ApiResponse<Object>> handleBookingConflict(BookingConflictException exception) {
		return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
	}

	@ExceptionHandler(VisitorStatusConflictException.class)
	public ResponseEntity<ApiResponse<Object>> handleVisitorStatusConflict(
			VisitorStatusConflictException exception) {
		return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
	}

	@ExceptionHandler(ComplaintStatusConflictException.class)
	public ResponseEntity<ApiResponse<Object>> handleComplaintStatusConflict(
			ComplaintStatusConflictException exception) {
		return buildResponse(HttpStatus.CONFLICT, exception.getMessage());
	}

	// CONCEPT: Request validation mapping - reports the first invalid request field as a bad request.
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotValid(
			MethodArgumentNotValidException exception) {
		String message = exception.getBindingResult().getFieldErrors().stream()
				.findFirst()
				.map(error -> error.getField() + ": " + error.getDefaultMessage())
				.orElse("Request validation failed");
		return buildResponse(HttpStatus.BAD_REQUEST, message);
	}

	// CONCEPT: Constraint validation mapping - returns constraint violations as a bad request.
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiResponse<Object>> handleConstraintViolation(ConstraintViolationException exception) {
		return buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage());
	}

	// CONCEPT: Error response factory - applies an HTTP status and standard response envelope together.
	private ResponseEntity<ApiResponse<Object>> buildResponse(HttpStatus status, String message) {
		ApiResponse<Object> body = new ApiResponse<>(false, message, null);
		return ResponseEntity.status(status).body(body);
	}
}
