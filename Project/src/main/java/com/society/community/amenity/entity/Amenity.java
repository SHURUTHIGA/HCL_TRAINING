package com.society.community.amenity.entity;

import com.society.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalTime;

@Entity
@Table(name = "amenities")
public class Amenity extends BaseEntity {

	@NotBlank
	@Size(max = 100)
	@Column(name = "name", nullable = false, unique = true, length = 100)
	private String name;

	@Size(max = 500)
	@Column(name = "description", length = 500)
	private String description;

	@NotBlank
	@Size(max = 150)
	@Column(name = "location", nullable = false, length = 150)
	private String location;

	@NotNull
	@Column(name = "opening_time", nullable = false)
	private LocalTime openingTime;

	@NotNull
	@Column(name = "closing_time", nullable = false)
	private LocalTime closingTime;

	@NotNull
	@Min(1)
	@Column(name = "capacity", nullable = false)
	private Integer capacity;

	@NotNull
	@Column(name = "booking_required", nullable = false)
	private Boolean bookingRequired;

	@NotNull
	@Column(name = "is_active", nullable = false)
	private Boolean active;

	public Amenity() {
	}

	public Amenity(String name, String description, String location, LocalTime openingTime, LocalTime closingTime,
			Integer capacity, Boolean bookingRequired, Boolean active) {
		this.name = name;
		this.description = description;
		this.location = location;
		this.openingTime = openingTime;
		this.closingTime = closingTime;
		this.capacity = capacity;
		this.bookingRequired = bookingRequired;
		this.active = active;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public LocalTime getOpeningTime() {
		return openingTime;
	}

	public void setOpeningTime(LocalTime openingTime) {
		this.openingTime = openingTime;
	}

	public LocalTime getClosingTime() {
		return closingTime;
	}

	public void setClosingTime(LocalTime closingTime) {
		this.closingTime = closingTime;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public Boolean getBookingRequired() {
		return bookingRequired;
	}

	public void setBookingRequired(Boolean bookingRequired) {
		this.bookingRequired = bookingRequired;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}
}
