package com.society.society.resident.dto;

import com.society.society.resident.entity.Resident;
import java.time.LocalDateTime;

public record ResidentResponse(
		Long id,
		String fullName,
		String email,
		String phone,
		Long flatId,
		String flatNumber,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static ResidentResponse from(Resident resident) {
		return new ResidentResponse(
				resident.getId(),
				resident.getFullName(),
				resident.getEmail(),
				resident.getPhone(),
				resident.getFlat().getId(),
				resident.getFlat().getFlatNumber(),
				resident.getCreatedAt(),
				resident.getUpdatedAt());
	}
}
