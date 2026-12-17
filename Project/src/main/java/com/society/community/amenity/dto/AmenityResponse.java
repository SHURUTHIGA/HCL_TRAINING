package com.society.community.amenity.dto;

import com.society.community.amenity.entity.Amenity;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record AmenityResponse(
		Long id,
		String name,
		String description,
		String location,
		LocalTime openingTime,
		LocalTime closingTime,
		Integer capacity,
		Boolean bookingRequired,
		Boolean active,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static AmenityResponse from(Amenity amenity) {
		return new AmenityResponse(
				amenity.getId(),
				amenity.getName(),
				amenity.getDescription(),
				amenity.getLocation(),
				amenity.getOpeningTime(),
				amenity.getClosingTime(),
				amenity.getCapacity(),
				amenity.getBookingRequired(),
				amenity.getActive(),
				amenity.getCreatedAt(),
				amenity.getUpdatedAt());
	}
}
