package com.society.common;

// CONCEPT: Standard API envelope - keeps success state, message, and payload consistent across responses.
public class ApiResponse<T> {

	// CONCEPT: Response outcome - indicates whether the request succeeded.
	private boolean success;

	// CONCEPT: Response message - provides a readable outcome description.
	private String message;

	// CONCEPT: Response payload - carries the typed result or null when no data is available.
	private T data;

	// CONCEPT: Default response constructor - supports frameworks and serializers that instantiate then populate.
	public ApiResponse() {
	}

	// CONCEPT: Complete response constructor - initializes all fields for a ready-to-serialize response.
	public ApiResponse(boolean success, String message, T data) {
		this.success = success;
		this.message = message;
		this.data = data;
	}

	// CONCEPT: Outcome accessor - exposes whether the request succeeded.
	public boolean isSuccess() {
		return success;
	}

	// CONCEPT: Outcome mutator - sets whether the request succeeded.
	public void setSuccess(boolean success) {
		this.success = success;
	}

	// CONCEPT: Message accessor - exposes the response description.
	public String getMessage() {
		return message;
	}

	// CONCEPT: Message mutator - sets the response description.
	public void setMessage(String message) {
		this.message = message;
	}

	// CONCEPT: Payload accessor - exposes the typed response data.
	public T getData() {
		return data;
	}

	// CONCEPT: Payload mutator - sets the typed response data.
	public void setData(T data) {
		this.data = data;
	}
}
