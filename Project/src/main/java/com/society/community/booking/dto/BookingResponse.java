package com.society.community.booking.dto;

import com.society.community.amenity.entity.AmenityBooking;
import com.society.community.booking.entity.BookingStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record BookingResponse(
		Long id,
		Long residentId,
		String residentName,
		Long amenityId,
		String amenityName,
		LocalDate bookingDate,
		LocalTime startTime,
		LocalTime endTime,
		BookingStatus status,
		String remarks,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static BookingResponse from(AmenityBooking booking) {
		return new BookingResponse(
				booking.getId(),
				booking.getResident().getId(),
				booking.getResident().getFullName(),
				booking.getAmenity().getId(),
				booking.getAmenity().getName(),
				booking.getBookingDate(),
				booking.getStartTime(),
				booking.getEndTime(),
				booking.getStatus(),
				booking.getRemarks(),
				booking.getCreatedAt(),
				booking.getUpdatedAt());
	}
}
