package com.society.exception;

// CONCEPT: Duplicate resource exception - represents an attempt to create an already-existing resource.
public class DuplicateResourceException extends RuntimeException {

	// CONCEPT: Message constructor - supplies the duplicate resource context.
	public DuplicateResourceException(String message) {
		super(message);
	}
}
