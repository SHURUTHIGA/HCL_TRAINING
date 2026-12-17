package com.society.community.notice.entity;

import com.society.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity
@Table(name = "notices")
public class Notice extends BaseEntity {

	@NotBlank
	@Size(max = 150)
	@Column(name = "title", nullable = false, length = 150)
	private String title;

	@NotBlank
	@Size(max = 2000)
	@Column(name = "description", nullable = false, length = 2000)
	private String description;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "notice_type", nullable = false, length = 30)
	private NoticeType noticeType;

	@NotNull
	@Column(name = "publish_date", nullable = false)
	private LocalDate publishDate;

	@Column(name = "expiry_date")
	private LocalDate expiryDate;

	@NotNull
	@Column(name = "active", nullable = false)
	private Boolean active = Boolean.TRUE;

	public Notice() {
	}

	public Notice(String title, String description, NoticeType noticeType,
			LocalDate publishDate, LocalDate expiryDate, Boolean active) {
		this.title = title;
		this.description = description;
		this.noticeType = noticeType;
		this.publishDate = publishDate;
		this.expiryDate = expiryDate;
		this.active = active;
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

	public NoticeType getNoticeType() {
		return noticeType;
	}

	public void setNoticeType(NoticeType noticeType) {
		this.noticeType = noticeType;
	}

	public LocalDate getPublishDate() {
		return publishDate;
	}

	public void setPublishDate(LocalDate publishDate) {
		this.publishDate = publishDate;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}
}
