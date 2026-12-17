package com.society.community.visitor.dto;

import com.society.community.visitor.entity.Visitor;
import com.society.community.visitor.entity.VisitorStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record VisitorResponse(
		Long id,
		String visitorName,
		String phoneNumber,
		String purpose,
		Long residentId,
		String residentName,
		Long flatId,
		String flatNumber,
		LocalDate visitDate,
		LocalTime checkInTime,
		LocalTime checkOutTime,
		VisitorStatus status,
		String remarks,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static VisitorResponse from(Visitor visitor) {
		return new VisitorResponse(
				visitor.getId(),
				visitor.getVisitorName(),
				visitor.getPhoneNumber(),
				visitor.getPurpose(),
				visitor.getResident().getId(),
				visitor.getResident().getFullName(),
				visitor.getFlat().getId(),
				visitor.getFlat().getFlatNumber(),
				visitor.getVisitDate(),
				visitor.getCheckInTime(),
				visitor.getCheckOutTime(),
				visitor.getStatus(),
				visitor.getRemarks(),
				visitor.getCreatedAt(),
				visitor.getUpdatedAt());
	}
}
