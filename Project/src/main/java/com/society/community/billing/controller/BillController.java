package com.society.community.billing.controller;

import com.society.common.ApiResponse;
import com.society.community.billing.dto.BillRequest;
import com.society.community.billing.dto.BillResponse;
import com.society.community.billing.service.BillService;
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
@RequestMapping("/billing")
public class BillController {

	private final BillService billService;

	public BillController(BillService billService) {
		this.billService = billService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<BillResponse>>> getAllBills() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Bills retrieved successfully",
				billService.findAll()));
	}

	@GetMapping("/pending")
	public ResponseEntity<ApiResponse<List<BillResponse>>> getPendingBills() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Pending bills retrieved successfully",
				billService.findPending()));
	}

	@GetMapping("/resident/{residentId}")
	public ResponseEntity<ApiResponse<List<BillResponse>>> getBillsByResident(@PathVariable Long residentId) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Resident bills retrieved successfully",
				billService.findByResidentId(residentId)));
	}

	@GetMapping("/flat/{flatId}")
	public ResponseEntity<ApiResponse<List<BillResponse>>> getBillsByFlat(@PathVariable Long flatId) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Flat bills retrieved successfully",
				billService.findByFlatId(flatId)));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<BillResponse>> getBillById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Bill retrieved successfully",
				billService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<BillResponse>> createBill(@Valid @RequestBody BillRequest request) {
		BillResponse createdBill = billService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Bill created successfully", createdBill));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<BillResponse>> updateBill(
			@PathVariable Long id,
			@Valid @RequestBody BillRequest request) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Bill updated successfully",
				billService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteBill(@PathVariable Long id) {
		billService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Bill deleted successfully", null));
	}
}
