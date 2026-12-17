package com.society.community.visitor.dto;

import com.society.community.visitor.entity.VisitorStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalTime;

public record VisitorRequest(
		@NotBlank @Size(max = 150) String visitorName,
		@NotBlank @Pattern(regexp = "^\\+?[0-9][0-9 -]{6,19}$", message = "must be a valid phone number")
		@Size(max = 20) String phoneNumber,
		@NotBlank @Size(max = 255) String purpose,
		@NotNull @Positive Long residentId,
		@NotNull @Positive Long flatId,
		@NotNull LocalDate visitDate,
		LocalTime checkInTime,
		LocalTime checkOutTime,
		VisitorStatus status,
		@Size(max = 500) String remarks) {

	@AssertTrue(message = "checkOutTime cannot be before checkInTime")
	public boolean isValidVisitTimes() {
		return checkInTime == null || checkOutTime == null || !checkOutTime.isBefore(checkInTime);
	}
}
