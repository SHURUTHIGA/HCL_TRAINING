package com.society.community.visitor.entity;

import com.society.common.BaseEntity;
import com.society.society.flat.entity.Flat;
import com.society.society.resident.entity.Resident;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "visitors")
public class Visitor extends BaseEntity {

	@NotBlank
	@Size(max = 150)
	@Column(name = "visitor_name", nullable = false, length = 150)
	private String visitorName;

	@NotBlank
	@Pattern(regexp = "^\\+?[0-9][0-9 -]{6,19}$", message = "must be a valid phone number")
	@Column(name = "phone_number", nullable = false, length = 20)
	private String phoneNumber;

	@NotBlank
	@Size(max = 255)
	@Column(name = "purpose", nullable = false, length = 255)
	private String purpose;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resident_id", nullable = false)
	private Resident resident;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "flat_id", nullable = false)
	private Flat flat;

	@NotNull
	@Column(name = "visit_date", nullable = false)
	private LocalDate visitDate;

	@Column(name = "check_in_time")
	private LocalTime checkInTime;

	@Column(name = "check_out_time")
	private LocalTime checkOutTime;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false, length = 20)
	private VisitorStatus status = VisitorStatus.EXPECTED;

	@Size(max = 500)
	@Column(name = "remarks", length = 500)
	private String remarks;

	public Visitor() {
	}

	public Visitor(String visitorName, String phoneNumber, String purpose, Resident resident,
			Flat flat, LocalDate visitDate, LocalTime checkInTime, LocalTime checkOutTime,
			VisitorStatus status, String remarks) {
		this.visitorName = visitorName;
		this.phoneNumber = phoneNumber;
		this.purpose = purpose;
		this.resident = resident;
		this.flat = flat;
		this.visitDate = visitDate;
		this.checkInTime = checkInTime;
		this.checkOutTime = checkOutTime;
		this.status = status;
		this.remarks = remarks;
	}

	public String getVisitorName() {
		return visitorName;
	}

	public void setVisitorName(String visitorName) {
		this.visitorName = visitorName;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public Resident getResident() {
		return resident;
	}

	public void setResident(Resident resident) {
		this.resident = resident;
	}

	public Flat getFlat() {
		return flat;
	}

	public void setFlat(Flat flat) {
		this.flat = flat;
	}

	public LocalDate getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(LocalDate visitDate) {
		this.visitDate = visitDate;
	}

	public LocalTime getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(LocalTime checkInTime) {
		this.checkInTime = checkInTime;
	}

	public LocalTime getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(LocalTime checkOutTime) {
		this.checkOutTime = checkOutTime;
	}

	public VisitorStatus getStatus() {
		return status;
	}

	public void setStatus(VisitorStatus status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
