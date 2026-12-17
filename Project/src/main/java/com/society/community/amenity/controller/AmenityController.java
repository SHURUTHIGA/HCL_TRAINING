package com.society.community.amenity.controller;

import com.society.common.ApiResponse;
import com.society.community.amenity.dto.AmenityRequest;
import com.society.community.amenity.dto.AmenityResponse;
import com.society.community.amenity.service.AmenityService;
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
@RequestMapping("/amenities")
public class AmenityController {

	private final AmenityService amenityService;

	public AmenityController(AmenityService amenityService) {
		this.amenityService = amenityService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<AmenityResponse>>> getAllAmenities() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Amenities retrieved successfully",
				amenityService.findAll()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<AmenityResponse>> getAmenityById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Amenity retrieved successfully",
				amenityService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<AmenityResponse>> createAmenity(
			@Valid @RequestBody AmenityRequest amenityRequest) {
		AmenityResponse createdAmenity = amenityService.create(amenityRequest);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Amenity created successfully", createdAmenity));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<AmenityResponse>> updateAmenity(
			@PathVariable Long id,
			@Valid @RequestBody AmenityRequest amenityRequest) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Amenity updated successfully",
				amenityService.update(id, amenityRequest)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteAmenity(@PathVariable Long id) {
		amenityService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Amenity deleted successfully", null));
	}
}
