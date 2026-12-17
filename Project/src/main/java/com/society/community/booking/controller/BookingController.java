package com.society.community.booking.controller;

import com.society.common.ApiResponse;
import com.society.community.booking.dto.BookingRequest;
import com.society.community.booking.dto.BookingResponse;
import com.society.community.booking.service.BookingService;
import com.society.exception.BookingConflictException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
public class BookingController {

	private final BookingService bookingService;

	public BookingController(BookingService bookingService) {
		this.bookingService = bookingService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<BookingResponse>>> getAllBookings() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Bookings retrieved successfully",
				bookingService.findAll()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<BookingResponse>> getBookingById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Booking retrieved successfully",
				bookingService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<BookingResponse>> createBooking(
			@Valid @RequestBody BookingRequest request) throws BookingConflictException {
		BookingResponse createdBooking = bookingService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Booking created successfully", createdBooking));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<BookingResponse>> updateBooking(
			@PathVariable Long id,
			@Valid @RequestBody BookingRequest request) throws BookingConflictException {
		return ResponseEntity.ok(new ApiResponse<>(true, "Booking updated successfully",
				bookingService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteBooking(@PathVariable Long id) {
		bookingService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Booking deleted successfully", null));
	}
}
