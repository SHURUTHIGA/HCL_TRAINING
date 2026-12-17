package com.society.community.complaint.controller;

import com.society.common.ApiResponse;
import com.society.community.complaint.dto.ComplaintRequest;
import com.society.community.complaint.dto.ComplaintResponse;
import com.society.community.complaint.service.ComplaintService;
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
@RequestMapping("/complaints")
public class ComplaintController {

	private final ComplaintService complaintService;

	public ComplaintController(ComplaintService complaintService) {
		this.complaintService = complaintService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<ComplaintResponse>>> getAllComplaints() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Complaints retrieved successfully",
				complaintService.findAll()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<ComplaintResponse>> getComplaintById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Complaint retrieved successfully",
				complaintService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<ComplaintResponse>> createComplaint(
			@Valid @RequestBody ComplaintRequest request) {
		ComplaintResponse createdComplaint = complaintService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Complaint created successfully", createdComplaint));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ComplaintResponse>> updateComplaint(
			@PathVariable Long id,
			@Valid @RequestBody ComplaintRequest request) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Complaint updated successfully",
				complaintService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteComplaint(@PathVariable Long id) {
		complaintService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Complaint deleted successfully", null));
	}
}
