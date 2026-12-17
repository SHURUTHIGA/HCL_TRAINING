package com.society.community.expense.controller;

import com.society.common.ApiResponse;
import com.society.community.expense.dto.ExpenseRequest;
import com.society.community.expense.dto.ExpenseResponse;
import com.society.community.expense.service.ExpenseService;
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
@RequestMapping("/expenses")
public class ExpenseController {

	private final ExpenseService expenseService;

	public ExpenseController(ExpenseService expenseService) {
		this.expenseService = expenseService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getAllExpenses() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Expenses retrieved successfully",
				expenseService.findAll()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<ExpenseResponse>> getExpenseById(@PathVariable Long id) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Expense retrieved successfully",
				expenseService.findById(id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(
			@Valid @RequestBody ExpenseRequest request) {
		ExpenseResponse createdExpense = expenseService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "Expense created successfully", createdExpense));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ExpenseResponse>> updateExpense(
			@PathVariable Long id,
			@Valid @RequestBody ExpenseRequest request) {
		return ResponseEntity.ok(new ApiResponse<>(true, "Expense updated successfully",
				expenseService.update(id, request)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> deleteExpense(@PathVariable Long id) {
		expenseService.delete(id);
		return ResponseEntity.ok(new ApiResponse<>(true, "Expense deleted successfully", null));
	}
}
