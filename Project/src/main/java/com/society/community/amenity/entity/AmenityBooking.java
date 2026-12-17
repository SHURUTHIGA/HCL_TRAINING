package com.society.community.amenity.entity;

import com.society.common.BaseEntity;
import com.society.society.resident.entity.Resident;
import com.society.community.booking.entity.BookingStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "amenity_bookings")
public class AmenityBooking extends BaseEntity {

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resident_id", nullable = false)
	private Resident resident;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "amenity_id", nullable = false)
	private Amenity amenity;

	@NotNull
	@Column(name = "booking_date", nullable = false)
	private LocalDate bookingDate;

	@NotNull
	@Column(name = "start_time", nullable = false)
	private LocalTime startTime;

	@NotNull
	@Column(name = "end_time", nullable = false)
	private LocalTime endTime;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false, length = 20)
	private BookingStatus status = BookingStatus.PENDING;

	@Size(max = 500)
	@Column(name = "remarks", length = 500)
	private String remarks;

	public AmenityBooking() {
	}

	public AmenityBooking(Resident resident, Amenity amenity, LocalDate bookingDate,
			LocalTime startTime, LocalTime endTime, BookingStatus status, String remarks) {
		this.resident = resident;
		this.amenity = amenity;
		this.bookingDate = bookingDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.status = status;
		this.remarks = remarks;
	}

	public Resident getResident() {
		return resident;
	}

	public void setResident(Resident resident) {
		this.resident = resident;
	}

	public Amenity getAmenity() {
		return amenity;
	}

	public void setAmenity(Amenity amenity) {
		this.amenity = amenity;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public BookingStatus getStatus() {
		return status;
	}

	public void setStatus(BookingStatus status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
