package com.society.community.booking.dto;

import com.society.community.booking.entity.BookingStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalTime;

public record BookingRequest(
		@NotNull @Positive Long residentId,
		@NotNull @Positive Long amenityId,
		@NotNull LocalDate bookingDate,
		@NotNull LocalTime startTime,
		@NotNull LocalTime endTime,
		BookingStatus status,
		@Size(max = 500) String remarks) {

	@AssertTrue(message = "endTime must be later than startTime")
	public boolean isValidTimeRange() {
		return startTime == null || endTime == null || startTime.isBefore(endTime);
	}
}
