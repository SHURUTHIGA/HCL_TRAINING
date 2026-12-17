package com.society.society.resident.controller;

import com.society.common.ApiResponse;
import com.society.society.resident.dto.ResidentRequest;
import com.society.society.resident.dto.ResidentResponse;
import com.society.society.resident.service.ResidentService;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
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
@RequestMapping("/residents")
public class ResidentController {

	private final ResidentService residentService;

	public ResidentController(ResidentService residentService) {
		this.residentService = residentService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<Page<ResidentResponse>>> getAllResidents(
			@ParameterObject @PageableDefault(size = 10, sort = "id") Pageable pageable) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Residents retrieved successfully",
				residentService.findAll(pageable)));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<ResidentResponse>> getResidentById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Resident retrieved successfully",
				residentService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<ResidentResponse>> createResident(
			@Valid @RequestBody ResidentRequest request) {
		ResidentResponse createdResident = residentService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Resident created successfully", createdResident));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ResidentResponse>> updateResident(
			@PathVariable Long id,
			@Valid @RequestBody ResidentRequest request) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Resident updated successfully",
				residentService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteResident(@PathVariable Long id) {
		residentService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Resident deleted successfully", null));
	}
}
