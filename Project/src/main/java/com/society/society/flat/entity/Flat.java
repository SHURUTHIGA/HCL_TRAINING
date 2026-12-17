package com.society.society.flat.entity;

import com.society.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "flats")
public class Flat extends BaseEntity {

	@NotBlank
	@Size(max = 30)
	@Column(name = "flat_number", nullable = false, unique = true, length = 30)
	private String flatNumber;

	public Flat() {
	}

	public Flat(String flatNumber) {
		this.flatNumber = flatNumber;
	}

	public String getFlatNumber() {
		return flatNumber;
	}

	public void setFlatNumber(String flatNumber) {
		this.flatNumber = flatNumber;
	}
}
