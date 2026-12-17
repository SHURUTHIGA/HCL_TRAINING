package com.society.community.complaint.dto;

import com.society.community.complaint.entity.ComplaintCategory;
import com.society.community.complaint.entity.ComplaintPriority;
import com.society.community.complaint.entity.ComplaintStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record ComplaintRequest(
		@NotBlank @Size(max = 150) String title,
		@NotBlank @Size(max = 2000) String description,
		@NotNull @Positive Long residentId,
		@NotNull @Positive Long flatId,
		@NotNull ComplaintCategory category,
		@NotNull ComplaintPriority priority,
		ComplaintStatus status,
		@PastOrPresent LocalDate createdDate,
		LocalDate resolvedDate,
		@Size(max = 1000) String remarks) {

	@AssertTrue(message = "resolvedDate cannot be before createdDate")
	public boolean isResolvedDateValid() {
		return resolvedDate == null
				|| (createdDate == null || !resolvedDate.isBefore(createdDate));
	}
}
