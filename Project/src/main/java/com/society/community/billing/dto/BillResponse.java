package com.society.community.billing.dto;

import com.society.community.billing.entity.Bill;
import com.society.community.billing.entity.BillPaymentMethod;
import com.society.community.billing.entity.BillPaymentStatus;
import com.society.community.billing.entity.BillType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record BillResponse(
		Long id,
		String billNumber,
		Long residentId,
		String residentName,
		Long flatId,
		String flatNumber,
		BillType billType,
		Integer billingMonth,
		Integer billingYear,
		BigDecimal amount,
		LocalDate dueDate,
		LocalDate paymentDate,
		BillPaymentStatus paymentStatus,
		BillPaymentMethod paymentMethod,
		String remarks,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static BillResponse from(Bill bill) {
		return new BillResponse(
				bill.getId(),
				bill.getBillNumber(),
				bill.getResident().getId(),
				bill.getResident().getFullName(),
				bill.getFlat().getId(),
				bill.getFlat().getFlatNumber(),
				bill.getBillType(),
				bill.getBillingMonth(),
				bill.getBillingYear(),
				bill.getAmount(),
				bill.getDueDate(),
				bill.getPaymentDate(),
				bill.getPaymentStatus(),
				bill.getPaymentMethod(),
				bill.getRemarks(),
				bill.getCreatedAt(),
				bill.getUpdatedAt());
	}
}
