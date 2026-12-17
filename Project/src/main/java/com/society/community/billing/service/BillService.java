package com.society.community.billing.service;

import com.society.community.billing.dto.BillRequest;
import com.society.community.billing.dto.BillResponse;
import com.society.community.billing.entity.Bill;
import com.society.community.billing.entity.BillPaymentStatus;
import com.society.community.billing.repository.BillRepository;
import com.society.exception.DuplicateResourceException;
import com.society.exception.InvalidRequestException;
import com.society.exception.ResourceNotFoundException;
import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BillService {

	private final BillRepository billRepository;
	private final ResidentRepository residentRepository;
	private final FlatRepository flatRepository;

	public BillService(BillRepository billRepository,
			ResidentRepository residentRepository,
			FlatRepository flatRepository) {
		this.billRepository = billRepository;
		this.residentRepository = residentRepository;
		this.flatRepository = flatRepository;
	}

	@Transactional(readOnly = true)
	public List<BillResponse> findAll() {
		return billRepository.findAll().stream()
				.map(BillResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public BillResponse findById(Long id) {
		return BillResponse.from(getBill(id));
	}

	@Transactional(readOnly = true)
	public List<BillResponse> findByResidentId(Long residentId) {
		return billRepository.findAllByResidentIdOrderByCreatedAtDesc(residentId).stream()
				.map(BillResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public List<BillResponse> findByFlatId(Long flatId) {
		return billRepository.findAllByFlatIdOrderByCreatedAtDesc(flatId).stream()
				.map(BillResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public List<BillResponse> findPending() {
		return billRepository.findAllByPaymentStatusOrderByDueDateAsc(BillPaymentStatus.PENDING).stream()
				.map(BillResponse::from)
				.toList();
	}

	public BillResponse create(BillRequest request) {
		Resident resident = getResident(request.residentId());
		Flat flat = getFlat(request.flatId());
		validateNotDuplicate(request, null);
		validatePaymentDate(request.paymentDate(), LocalDate.now());

		Bill bill = new Bill(
				generateBillNumber(),
				resident,
				flat,
				request.billType(),
				request.billingMonth(),
				request.billingYear(),
				request.amount(),
				request.dueDate(),
				request.paymentDate(),
				request.paymentStatus(),
				request.paymentMethod(),
				request.remarks());
		return BillResponse.from(billRepository.save(bill));
	}

	public BillResponse update(Long id, BillRequest request) {
		Bill bill = getBill(id);
		validateNotDuplicate(request, id);
		validatePaymentDate(request.paymentDate(), bill.getCreatedAt().toLocalDate());

		bill.setResident(getResident(request.residentId()));
		bill.setFlat(getFlat(request.flatId()));
		bill.setBillType(request.billType());
		bill.setBillingMonth(request.billingMonth());
		bill.setBillingYear(request.billingYear());
		bill.setAmount(request.amount());
		bill.setDueDate(request.dueDate());
		bill.setPaymentDate(request.paymentDate());
		bill.setPaymentStatus(request.paymentStatus());
		bill.setPaymentMethod(request.paymentMethod());
		bill.setRemarks(request.remarks());
		return BillResponse.from(billRepository.save(bill));
	}

	public void delete(Long id) {
		billRepository.delete(getBill(id));
	}

	private void validateNotDuplicate(BillRequest request, Long excludedId) {
		boolean duplicate = excludedId == null
				? billRepository.existsByFlatIdAndBillTypeAndBillingMonthAndBillingYear(
						request.flatId(), request.billType(), request.billingMonth(), request.billingYear())
				: billRepository.existsByFlatIdAndBillTypeAndBillingMonthAndBillingYearAndIdNot(
						request.flatId(), request.billType(), request.billingMonth(), request.billingYear(),
						excludedId);
		if (duplicate) {
			throw new DuplicateResourceException(
					"A bill already exists for this flat, bill type, and billing period.");
		}
	}

	private void validatePaymentDate(LocalDate paymentDate, LocalDate billCreationDate) {
		if (paymentDate != null && paymentDate.isBefore(billCreationDate)) {
			throw new InvalidRequestException("paymentDate cannot be before the bill creation date.");
		}
	}

	private String generateBillNumber() {
		return "BILL-" + UUID.randomUUID().toString().toUpperCase(Locale.ROOT);
	}

	private Bill getBill(Long id) {
		return billRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + id));
	}

	private Resident getResident(Long id) {
		return residentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Resident not found with id: " + id));
	}

	private Flat getFlat(Long id) {
		return flatRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Flat not found with id: " + id));
	}
}
