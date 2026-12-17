package com.society.society.flat.controller;

import com.society.common.ApiResponse;
import com.society.society.flat.dto.FlatRequest;
import com.society.society.flat.dto.FlatResponse;
import com.society.society.flat.service.FlatService;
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
@RequestMapping("/flats")
public class FlatController {

	private final FlatService flatService;

	public FlatController(FlatService flatService) {
		this.flatService = flatService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<FlatResponse>>> getAllFlats() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Flats retrieved successfully", flatService.findAll()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<FlatResponse>> getFlatById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Flat retrieved successfully", flatService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<FlatResponse>> createFlat(@Valid @RequestBody FlatRequest request) {
		FlatResponse createdFlat = flatService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Flat created successfully", createdFlat));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<FlatResponse>> updateFlat(
			@PathVariable Long id,
			@Valid @RequestBody FlatRequest request) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Flat updated successfully", flatService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteFlat(@PathVariable Long id) {
		flatService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Flat deleted successfully", null));
	}
}
