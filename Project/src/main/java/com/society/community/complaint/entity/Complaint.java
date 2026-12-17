package com.society.community.complaint.entity;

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
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity
@Table(name = "complaints")
public class Complaint extends BaseEntity {

	@NotBlank
	@Size(max = 150)
	@Column(name = "title", nullable = false, length = 150)
	private String title;

	@NotBlank
	@Size(max = 2000)
	@Column(name = "description", nullable = false, length = 2000)
	private String description;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resident_id", nullable = false)
	private Resident resident;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "flat_id", nullable = false)
	private Flat flat;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "category", nullable = false, length = 40)
	private ComplaintCategory category;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "priority", nullable = false, length = 20)
	private ComplaintPriority priority;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false, length = 20)
	private ComplaintStatus status = ComplaintStatus.OPEN;

	@NotNull
	@Column(name = "created_date", nullable = false)
	private LocalDate createdDate;

	@Column(name = "resolved_date")
	private LocalDate resolvedDate;

	@Size(max = 1000)
	@Column(name = "remarks", length = 1000)
	private String remarks;

	public Complaint() {
	}

	public Complaint(String title, String description, Resident resident, Flat flat,
			ComplaintCategory category, ComplaintPriority priority, ComplaintStatus status,
			LocalDate createdDate, LocalDate resolvedDate, String remarks) {
		this.title = title;
		this.description = description;
		this.resident = resident;
		this.flat = flat;
		this.category = category;
		this.priority = priority;
		this.status = status;
		this.createdDate = createdDate;
		this.resolvedDate = resolvedDate;
		this.remarks = remarks;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public ComplaintCategory getCategory() {
		return category;
	}

	public void setCategory(ComplaintCategory category) {
		this.category = category;
	}

	public ComplaintPriority getPriority() {
		return priority;
	}

	public void setPriority(ComplaintPriority priority) {
		this.priority = priority;
	}

	public ComplaintStatus getStatus() {
		return status;
	}

	public void setStatus(ComplaintStatus status) {
		this.status = status;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	public LocalDate getResolvedDate() {
		return resolvedDate;
	}

	public void setResolvedDate(LocalDate resolvedDate) {
		this.resolvedDate = resolvedDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
