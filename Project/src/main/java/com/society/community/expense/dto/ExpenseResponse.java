package com.society.community.expense.dto;

import com.society.community.expense.entity.Expense;
import com.society.community.expense.entity.ExpenseCategory;
import com.society.community.expense.entity.ExpenseStatus;
import com.society.community.expense.entity.PaymentMethod;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ExpenseResponse(
		Long id,
		String title,
		String description,
		ExpenseCategory category,
		BigDecimal amount,
		LocalDate expenseDate,
		PaymentMethod paymentMethod,
		String paidTo,
		ExpenseStatus status,
		String remarks,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static ExpenseResponse from(Expense expense) {
		return new ExpenseResponse(
				expense.getId(),
				expense.getTitle(),
				expense.getDescription(),
				expense.getCategory(),
				expense.getAmount(),
				expense.getExpenseDate(),
				expense.getPaymentMethod(),
				expense.getPaidTo(),
				expense.getStatus(),
				expense.getRemarks(),
				expense.getCreatedAt(),
				expense.getUpdatedAt());
	}
}
