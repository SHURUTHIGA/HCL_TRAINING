package com.society.exception;

// CONCEPT: Booking conflict exception - represents a booking conflict that callers must explicitly handle.
public class BookingConflictException extends Exception {

	// CONCEPT: Message constructor - supplies the booking conflict context.
	public BookingConflictException(String message) {
		super(message);
	}
}
