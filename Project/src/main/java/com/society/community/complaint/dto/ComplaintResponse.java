package com.society.community.complaint.dto;

import com.society.community.complaint.entity.Complaint;
import com.society.community.complaint.entity.ComplaintCategory;
import com.society.community.complaint.entity.ComplaintPriority;
import com.society.community.complaint.entity.ComplaintStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ComplaintResponse(
		Long id,
		String title,
		String description,
		Long residentId,
		String residentName,
		Long flatId,
		String flatNumber,
		ComplaintCategory category,
		ComplaintPriority priority,
		ComplaintStatus status,
		LocalDate createdDate,
		LocalDate resolvedDate,
		String remarks,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static ComplaintResponse from(Complaint complaint) {
		return new ComplaintResponse(
				complaint.getId(),
				complaint.getTitle(),
				complaint.getDescription(),
				complaint.getResident().getId(),
				complaint.getResident().getFullName(),
				complaint.getFlat().getId(),
				complaint.getFlat().getFlatNumber(),
				complaint.getCategory(),
				complaint.getPriority(),
				complaint.getStatus(),
				complaint.getCreatedDate(),
				complaint.getResolvedDate(),
				complaint.getRemarks(),
				complaint.getCreatedAt(),
				complaint.getUpdatedAt());
	}
}
