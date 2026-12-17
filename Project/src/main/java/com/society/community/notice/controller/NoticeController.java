package com.society.community.notice.controller;

import com.society.common.ApiResponse;
import com.society.community.notice.dto.NoticeRequest;
import com.society.community.notice.dto.NoticeResponse;
import com.society.community.notice.service.NoticeService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notices")
public class NoticeController {

	private final NoticeService noticeService;

	public NoticeController(NoticeService noticeService) {
		this.noticeService = noticeService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<NoticeResponse>>> getAllNotices() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Notices retrieved successfully",
				noticeService.findAll()));
	}

	@GetMapping("/active")
	public ResponseEntity<ApiResponse<List<NoticeResponse>>> getActiveNotices() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Active notices retrieved successfully",
				noticeService.findActive()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<NoticeResponse>> getNoticeById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Notice retrieved successfully",
				noticeService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<NoticeResponse>> createNotice(
			@Valid @RequestBody NoticeRequest request) {
		NoticeResponse createdNotice = noticeService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Notice created successfully", createdNotice));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<NoticeResponse>> updateNotice(
			@PathVariable Long id,
			@Valid @RequestBody NoticeRequest request) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Notice updated successfully",
				noticeService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteNotice(@PathVariable Long id) {
		noticeService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Notice deleted successfully", null));
	}
}
