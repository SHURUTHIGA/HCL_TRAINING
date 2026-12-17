package com.society.community.booking.service;

import com.society.community.amenity.entity.Amenity;
import com.society.community.amenity.entity.AmenityBooking;
import com.society.community.amenity.repository.AmenityRepository;
import com.society.community.booking.dto.BookingRequest;
import com.society.community.booking.dto.BookingResponse;
import com.society.community.booking.entity.BookingStatus;
import com.society.community.booking.repository.AmenityBookingRepository;
import com.society.exception.BookingConflictException;
import com.society.exception.ResourceNotFoundException;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BookingService {

	private final AmenityBookingRepository bookingRepository;
	private final AmenityRepository amenityRepository;
	private final ResidentRepository residentRepository;

	public BookingService(AmenityBookingRepository bookingRepository,
			AmenityRepository amenityRepository,
			ResidentRepository residentRepository) {
		this.bookingRepository = bookingRepository;
		this.amenityRepository = amenityRepository;
		this.residentRepository = residentRepository;
	}

	@Transactional(readOnly = true)
	public List<BookingResponse> findAll() {
		return bookingRepository.findAll().stream()
				.map(BookingResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public BookingResponse findById(Long id) {
		return BookingResponse.from(getBooking(id));
	}

	public BookingResponse create(BookingRequest request) throws BookingConflictException {
		Amenity amenity = getAmenity(request.amenityId());
		Resident resident = getResident(request.residentId());
		if (request.status() != BookingStatus.CANCELLED) {
			validateAmenityAndTime(amenity, request);
			validateNoOverlap(amenity.getId(), request, null);
		}

		AmenityBooking booking = new AmenityBooking(
				resident,
				amenity,
				request.bookingDate(),
				request.startTime(),
				request.endTime(),
				request.status() == null ? BookingStatus.PENDING : request.status(),
				request.remarks());
		return BookingResponse.from(bookingRepository.save(booking));
	}

	public BookingResponse update(Long id, BookingRequest request) throws BookingConflictException {
		AmenityBooking booking = getBooking(id);
		Amenity amenity = getAmenity(request.amenityId());
		Resident resident = getResident(request.residentId());
		BookingStatus effectiveStatus = request.status() == null ? booking.getStatus() : request.status();
		if (effectiveStatus != BookingStatus.CANCELLED) {
			validateAmenityAndTime(amenity, request);
			validateNoOverlap(amenity.getId(), request, id);
		}

		booking.setAmenity(amenity);
		booking.setResident(resident);
		booking.setBookingDate(request.bookingDate());
		booking.setStartTime(request.startTime());
		booking.setEndTime(request.endTime());
		if (request.status() != null) {
			booking.setStatus(request.status());
		}
		booking.setRemarks(request.remarks());
		return BookingResponse.from(bookingRepository.save(booking));
	}

	public void delete(Long id) {
		bookingRepository.delete(getBooking(id));
	}

	private void validateAmenityAndTime(Amenity amenity, BookingRequest request) throws BookingConflictException {
		if (!amenity.getActive()) {
			throw new BookingConflictException("Cannot book an inactive amenity.");
		}
		if (request.startTime().isBefore(amenity.getOpeningTime())
				|| request.endTime().isAfter(amenity.getClosingTime())) {
			throw new BookingConflictException("Booking time must be within the amenity operating hours.");
		}
	}

	private void validateNoOverlap(Long amenityId, BookingRequest request, Long excludedBookingId)
			throws BookingConflictException {
		long overlappingBookings = bookingRepository.countOverlappingBookings(
				amenityId,
				request.bookingDate(),
				request.startTime(),
				request.endTime(),
				BookingStatus.CANCELLED,
				excludedBookingId);
		if (overlappingBookings > 0) {
			throw new BookingConflictException("The amenity already has a booking during that time.");
		}
	}

	private AmenityBooking getBooking(Long id) {
		return bookingRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
	}

	private Amenity getAmenity(Long id) {
		return amenityRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Amenity not found with id: " + id));
	}

	private Resident getResident(Long id) {
		return residentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Resident not found with id: " + id));
	}
}
