package com.society.community.amenity.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.AssertTrue;
import java.time.LocalTime;

public record AmenityRequest(
		@NotBlank @Size(max = 100) String name,
		@Size(max = 500) String description,
		@NotBlank @Size(max = 150) String location,
		@NotNull LocalTime openingTime,
		@NotNull LocalTime closingTime,
		@NotNull @Min(1) Integer capacity,
		@NotNull Boolean bookingRequired,
		@NotNull Boolean active) {

	@AssertTrue(message = "closingTime must be later than openingTime")
	public boolean isValidOperatingHours() {
		return openingTime == null || closingTime == null || openingTime.isBefore(closingTime);
	}
}
