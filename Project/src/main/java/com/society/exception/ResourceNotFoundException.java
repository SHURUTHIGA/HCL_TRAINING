package com.society.exception;

// CONCEPT: Missing resource exception - represents a requested domain resource that does not exist.
public class ResourceNotFoundException extends RuntimeException {

	// CONCEPT: Message constructor - supplies the missing resource context.
	public ResourceNotFoundException(String message) {

		super(message);
	}
}
