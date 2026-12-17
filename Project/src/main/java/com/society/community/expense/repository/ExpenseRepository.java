package com.society.community.expense.repository;

import com.society.community.expense.entity.Expense;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

	boolean existsByTitleIgnoreCaseAndAmountAndExpenseDate(String title, BigDecimal amount, LocalDate expenseDate);

	boolean existsByTitleIgnoreCaseAndAmountAndExpenseDateAndIdNot(
			String title, BigDecimal amount, LocalDate expenseDate, Long id);
}
