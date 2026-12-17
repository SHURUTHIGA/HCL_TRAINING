package com.society.community.billing.entity;

import com.society.common.BaseEntity;
import com.society.society.flat.entity.Flat;
import com.society.society.resident.entity.Resident;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bills", uniqueConstraints = @UniqueConstraint(
		name = "uk_bills_flat_period",
		columnNames = {"flat_id", "bill_type", "billing_month", "billing_year"}))
public class Bill extends BaseEntity {

	@NotBlank
	@Size(max = 45)
	@Column(name = "bill_number", nullable = false, unique = true, length = 45)
	private String billNumber;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "resident_id", nullable = false)
	private Resident resident;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "flat_id", nullable = false)
	private Flat flat;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "bill_type", nullable = false, length = 30)
	private BillType billType;

	@NotNull
	@Min(1)
	@Max(12)
	@Column(name = "billing_month", nullable = false)
	private Integer billingMonth;

	@NotNull
	@Min(2000)
	@Max(9999)
	@Column(name = "billing_year", nullable = false)
	private Integer billingYear;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = false)
	@Digits(integer = 10, fraction = 2)
	@Column(name = "amount", nullable = false, precision = 12, scale = 2)
	private BigDecimal amount;

	@NotNull
	@Column(name = "due_date", nullable = false)
	private LocalDate dueDate;

	@Column(name = "payment_date")
	private LocalDate paymentDate;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(name = "payment_status", nullable = false, length = 20)
	private BillPaymentStatus paymentStatus;

	@Enumerated(EnumType.STRING)
	@Column(name = "payment_method", length = 30)
	private BillPaymentMethod paymentMethod;

	@Size(max = 1000)
	@Column(name = "remarks", length = 1000)
	private String remarks;

	public Bill() {
	}

	public Bill(String billNumber, Resident resident, Flat flat, BillType billType,
			Integer billingMonth, Integer billingYear, BigDecimal amount, LocalDate dueDate,
			LocalDate paymentDate, BillPaymentStatus paymentStatus,
			BillPaymentMethod paymentMethod, String remarks) {
		this.billNumber = billNumber;
		this.resident = resident;
		this.flat = flat;
		this.billType = billType;
		this.billingMonth = billingMonth;
		this.billingYear = billingYear;
		this.amount = amount;
		this.dueDate = dueDate;
		this.paymentDate = paymentDate;
		this.paymentStatus = paymentStatus;
		this.paymentMethod = paymentMethod;
		this.remarks = remarks;
	}

	public String getBillNumber() {
		return billNumber;
	}

	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}

	public Resident getResident() {
		return resident;
	}

	public void setResident(Resident resident) {
		this.resident = resident;
	}

	public Flat getFlat() {
		return flat;
	}

	public void setFlat(Flat flat) {
		this.flat = flat;
	}

	public BillType getBillType() {
		return billType;
	}

	public void setBillType(BillType billType) {
		this.billType = billType;
	}

	public Integer getBillingMonth() {
		return billingMonth;
	}

	public void setBillingMonth(Integer billingMonth) {
		this.billingMonth = billingMonth;
	}

	public Integer getBillingYear() {
		return billingYear;
	}

	public void setBillingYear(Integer billingYear) {
		this.billingYear = billingYear;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDate paymentDate) {
		this.paymentDate = paymentDate;
	}

	public BillPaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(BillPaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public BillPaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(BillPaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
}
