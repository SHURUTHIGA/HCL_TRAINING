package com.society.community.expense.entity;

import com.society.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense extends BaseEntity {

	@NotBlank
	@Size(max = 150)
	@Column(name = "title", nullable = false, length = 150)
	private String title;

	@Size(max = 1000)
	@Column(name = "description", length = 1000)
	private String description;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "category", nullable = false, length = 40)
	private ExpenseCategory category;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = false)
	@Column(name = "amount", nullable = false, precision = 12, scale = 2)
	private BigDecimal amount;

	@NotNull
	@Column(name = "expense_date", nullable = false)
	private LocalDate expenseDate;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "payment_method", nullable = false, length = 30)
	private PaymentMethod paymentMethod;

	@NotBlank
	@Size(max = 150)
	@Column(name = "paid_to", nullable = false, length = 150)
	private String paidTo;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false, length = 20)
	private ExpenseStatus status = ExpenseStatus.PENDING;

	@Size(max = 500)
	@Column(name = "remarks", length = 500)
	private String remarks;

	public Expense() {
	}

	public Expense(String title, String description, ExpenseCategory category, BigDecimal amount,
			LocalDate expenseDate, PaymentMethod paymentMethod, String paidTo, ExpenseStatus status, String remarks) {
		this.title = title;
		this.description = description;
		this.category = category;
		this.amount = amount;
		this.expenseDate = expenseDate;
		this.paymentMethod = paymentMethod;
		this.paidTo = paidTo;
		this.status = status;
		this.remarks = remarks;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public ExpenseCategory getCategory() {
		return category;
	}

	public void setCategory(ExpenseCategory category) {
		this.category = category;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDate getExpenseDate() {
		return expenseDate;
	}

	public void setExpenseDate(LocalDate expenseDate) {
		this.expenseDate = expenseDate;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaidTo() {
		return paidTo;
	}

	public void setPaidTo(String paidTo) {
		this.paidTo = paidTo;
	}

	public ExpenseStatus getStatus() {
		return status;
	}

	public void setStatus(ExpenseStatus status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
