package com.society.community.expense.dto;

import com.society.community.expense.entity.ExpenseCategory;
import com.society.community.expense.entity.ExpenseStatus;
import com.society.community.expense.entity.PaymentMethod;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseRequest(
		@NotBlank @Size(max = 150) String title,
		@Size(max = 1000) String description,
		@NotNull ExpenseCategory category,
		@NotNull @DecimalMin(value = "0.0", inclusive = false) BigDecimal amount,
		@NotNull @PastOrPresent LocalDate expenseDate,
		@NotNull PaymentMethod paymentMethod,
		@NotBlank @Size(max = 150) String paidTo,
		ExpenseStatus status,
		@Size(max = 500) String remarks) {
}
