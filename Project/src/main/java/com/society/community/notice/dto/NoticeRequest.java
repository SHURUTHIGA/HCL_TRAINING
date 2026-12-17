package com.society.community.notice.dto;

import com.society.community.notice.entity.NoticeType;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record NoticeRequest(
		@NotBlank @Size(max = 150) String title,
		@NotBlank @Size(max = 2000) String description,
		@NotNull NoticeType noticeType,
		@NotNull LocalDate publishDate,
		LocalDate expiryDate,
		@NotNull Boolean active) {

	@AssertTrue(message = "expiryDate cannot be before publishDate")
	public boolean isExpiryDateValid() {
		return expiryDate == null || publishDate == null || !expiryDate.isBefore(publishDate);
	}
}
