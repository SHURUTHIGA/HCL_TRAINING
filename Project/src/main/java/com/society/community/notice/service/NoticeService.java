package com.society.community.notice.service;

import com.society.community.notice.dto.NoticeRequest;
import com.society.community.notice.dto.NoticeResponse;
import com.society.community.notice.entity.Notice;
import com.society.community.notice.repository.NoticeRepository;
import com.society.exception.DuplicateResourceException;
import com.society.exception.ResourceNotFoundException;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class NoticeService {

	private final NoticeRepository noticeRepository;

	public NoticeService(NoticeRepository noticeRepository) {
		this.noticeRepository = noticeRepository;
	}

	@Transactional(readOnly = true)
	public List<NoticeResponse> findAll() {
		return noticeRepository.findAll().stream()
				.map(NoticeResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public List<NoticeResponse> findActive() {
		return noticeRepository.findCurrentlyActive(LocalDate.now()).stream()
				.map(NoticeResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public NoticeResponse findById(Long id) {
		return NoticeResponse.from(getNotice(id));
	}

	public NoticeResponse create(NoticeRequest request) {
		validateNotDuplicate(request, null);
		Notice notice = new Notice(
				request.title(),
				request.description(),
				request.noticeType(),
				request.publishDate(),
				request.expiryDate(),
				request.active());
		return NoticeResponse.from(noticeRepository.save(notice));
	}

	public NoticeResponse update(Long id, NoticeRequest request) {
		Notice notice = getNotice(id);
		validateNotDuplicate(request, id);

		notice.setTitle(request.title());
		notice.setDescription(request.description());
		notice.setNoticeType(request.noticeType());
		notice.setPublishDate(request.publishDate());
		notice.setExpiryDate(request.expiryDate());
		notice.setActive(request.active());
		return NoticeResponse.from(noticeRepository.save(notice));
	}

	public void delete(Long id) {
		noticeRepository.delete(getNotice(id));
	}

	private void validateNotDuplicate(NoticeRequest request, Long excludedId) {
		boolean duplicate = Boolean.TRUE.equals(request.active())
				&& (excludedId == null
						? noticeRepository.existsByTitleIgnoreCaseAndPublishDateAndActiveTrue(
								request.title(), request.publishDate())
						: noticeRepository.existsByTitleIgnoreCaseAndPublishDateAndActiveTrueAndIdNot(
								request.title(), request.publishDate(), excludedId));
		if (duplicate) {
			throw new DuplicateResourceException(
					"An active notice with the same title and publish date already exists.");
		}
	}

	private Notice getNotice(Long id) {
		return noticeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Notice not found with id: " + id));
	}
}
