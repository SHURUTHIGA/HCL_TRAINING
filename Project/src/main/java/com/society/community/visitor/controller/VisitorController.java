package com.society.community.visitor.controller;

import com.society.common.ApiResponse;
import com.society.community.visitor.dto.VisitorRequest;
import com.society.community.visitor.dto.VisitorResponse;
import com.society.community.visitor.service.VisitorService;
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
@RequestMapping("/visitors")
public class VisitorController {

	private final VisitorService visitorService;

	public VisitorController(VisitorService visitorService) {
		this.visitorService = visitorService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<VisitorResponse>>> getAllVisitors() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Visitors retrieved successfully",
				visitorService.findAll()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<VisitorResponse>> getVisitorById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Visitor retrieved successfully",
				visitorService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<VisitorResponse>> createVisitor(
			@Valid @RequestBody VisitorRequest request) {
		VisitorResponse createdVisitor = visitorService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Visitor created successfully", createdVisitor));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<VisitorResponse>> updateVisitor(
			@PathVariable Long id,
			@Valid @RequestBody VisitorRequest request) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Visitor updated successfully",
				visitorService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteVisitor(@PathVariable Long id) {
		visitorService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Visitor deleted successfully", null));
	}
}
