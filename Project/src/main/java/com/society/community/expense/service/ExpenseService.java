package com.society.community.expense.service;

import com.society.community.expense.dto.ExpenseRequest;
import com.society.community.expense.dto.ExpenseResponse;
import com.society.community.expense.entity.Expense;
import com.society.community.expense.entity.ExpenseStatus;
import com.society.community.expense.repository.ExpenseRepository;
import com.society.exception.DuplicateResourceException;
import com.society.exception.ResourceNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ExpenseService {

	private final ExpenseRepository expenseRepository;

	public ExpenseService(ExpenseRepository expenseRepository) {
		this.expenseRepository = expenseRepository;
	}

	@Transactional(readOnly = true)
	public List<ExpenseResponse> findAll() {
		return expenseRepository.findAll().stream()
				.map(ExpenseResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public ExpenseResponse findById(Long id) {
		return ExpenseResponse.from(getExpense(id));
	}

	public ExpenseResponse create(ExpenseRequest request) {
		validateNotDuplicate(request, null);
		Expense expense = new Expense(
				request.title(),
				request.description(),
				request.category(),
				request.amount(),
				request.expenseDate(),
				request.paymentMethod(),
				request.paidTo(),
				request.status() == null ? ExpenseStatus.PENDING : request.status(),
				request.remarks());
		return ExpenseResponse.from(expenseRepository.save(expense));
	}

	public ExpenseResponse update(Long id, ExpenseRequest request) {
		Expense expense = getExpense(id);
		validateNotDuplicate(request, id);

		expense.setTitle(request.title());
		expense.setDescription(request.description());
		expense.setCategory(request.category());
		expense.setAmount(request.amount());
		expense.setExpenseDate(request.expenseDate());
		expense.setPaymentMethod(request.paymentMethod());
		expense.setPaidTo(request.paidTo());
		expense.setStatus(request.status() == null ? expense.getStatus() : request.status());
		expense.setRemarks(request.remarks());
		return ExpenseResponse.from(expenseRepository.save(expense));
	}

	public void delete(Long id) {
		expenseRepository.delete(getExpense(id));
	}

	private void validateNotDuplicate(ExpenseRequest request, Long excludedId) {
		boolean duplicate = excludedId == null
				? expenseRepository.existsByTitleIgnoreCaseAndAmountAndExpenseDate(
						request.title(), request.amount(), request.expenseDate())
				: expenseRepository.existsByTitleIgnoreCaseAndAmountAndExpenseDateAndIdNot(
						request.title(), request.amount(), request.expenseDate(), excludedId);
		if (duplicate) {
			throw new DuplicateResourceException(
					"An expense with the same title, amount, and date already exists.");
		}
	}

	private Expense getExpense(Long id) {
		return expenseRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
	}
}
