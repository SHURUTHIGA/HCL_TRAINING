package com.society.community.booking.repository;

import com.society.community.amenity.entity.AmenityBooking;
import com.society.community.booking.entity.BookingStatus;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AmenityBookingRepository extends JpaRepository<AmenityBooking, Long> {

	@Query("""
			select count(booking)
			from AmenityBooking booking
			where booking.amenity.id = :amenityId
			  and booking.bookingDate = :bookingDate
			  and booking.status <> :ignoredStatus
			  and booking.startTime < :requestedEndTime
			  and booking.endTime > :requestedStartTime
			  and (:excludedBookingId is null or booking.id <> :excludedBookingId)
			""")
	long countOverlappingBookings(
			@Param("amenityId") Long amenityId,
			@Param("bookingDate") LocalDate bookingDate,
			@Param("requestedStartTime") LocalTime requestedStartTime,
			@Param("requestedEndTime") LocalTime requestedEndTime,
			@Param("ignoredStatus") BookingStatus ignoredStatus,
			@Param("excludedBookingId") Long excludedBookingId);
}
