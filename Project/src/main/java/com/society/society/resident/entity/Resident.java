package com.society.society.resident.entity;

import com.society.common.BaseEntity;
import com.society.society.flat.entity.Flat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "residents")
public class Resident extends BaseEntity {

	@NotBlank
	@Size(max = 150)
	@Column(name = "full_name", nullable = false, length = 150)
	private String fullName;

	@NotBlank
	@Email
	@Size(max = 255)
	@Column(name = "email", nullable = false, unique = true, length = 255)
	private String email;

	@Size(max = 30)
	@Column(name = "phone", length = 30)
	private String phone;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "flat_id", nullable = false)
	private Flat flat;

	public Resident() {
	}

	public Resident(String fullName, String email, String phone, Flat flat) {
		this.fullName = fullName;
		this.email = email;
		this.phone = phone;
		this.flat = flat;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Flat getFlat() {
		return flat;
	}

	public void setFlat(Flat flat) {
		this.flat = flat;
	}
}
