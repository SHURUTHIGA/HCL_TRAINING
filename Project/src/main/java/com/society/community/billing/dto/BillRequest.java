package com.society.community.billing.dto;

import com.society.community.billing.entity.BillPaymentMethod;
import com.society.community.billing.entity.BillPaymentStatus;
import com.society.community.billing.entity.BillType;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record BillRequest(
		@NotNull @Positive Long residentId,
		@NotNull @Positive Long flatId,
		@NotNull BillType billType,
		@NotNull @Min(1) @Max(12) Integer billingMonth,
		@NotNull @Min(2000) @Max(9999) Integer billingYear,
		@NotNull @DecimalMin(value = "0.0", inclusive = false) @Digits(integer = 10, fraction = 2)
		BigDecimal amount,
		@NotNull LocalDate dueDate,
		@PastOrPresent LocalDate paymentDate,
		@NotNull BillPaymentStatus paymentStatus,
		BillPaymentMethod paymentMethod,
		@Size(max = 1000) String remarks) {

	@AssertTrue(message = "paymentDate must be provided only when paymentStatus is PAID")
	public boolean isPaymentDateConsistentWithStatus() {
		if (paymentStatus == null) {
			return true;
		}
		return paymentStatus == BillPaymentStatus.PAID
				? paymentDate != null
				: paymentDate == null;
	}
}
