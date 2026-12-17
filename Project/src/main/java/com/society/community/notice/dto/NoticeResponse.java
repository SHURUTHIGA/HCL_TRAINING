package com.society.community.notice.dto;

import com.society.community.notice.entity.Notice;
import com.society.community.notice.entity.NoticeType;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record NoticeResponse(
		Long id,
		String title,
		String description,
		NoticeType noticeType,
		LocalDate publishDate,
		LocalDate expiryDate,
		Boolean active,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static NoticeResponse from(Notice notice) {
		return new NoticeResponse(
				notice.getId(),
				notice.getTitle(),
				notice.getDescription(),
				notice.getNoticeType(),
				notice.getPublishDate(),
				notice.getExpiryDate(),
				notice.getActive(),
				notice.getCreatedAt(),
				notice.getUpdatedAt());
	}
}
