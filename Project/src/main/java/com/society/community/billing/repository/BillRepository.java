package com.society.community.billing.repository;

import com.society.community.billing.entity.Bill;
import com.society.community.billing.entity.BillPaymentStatus;
import com.society.community.billing.entity.BillType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Long> {

	boolean existsByFlatIdAndBillTypeAndBillingMonthAndBillingYear(
			Long flatId, BillType billType, Integer billingMonth, Integer billingYear);

	boolean existsByFlatIdAndBillTypeAndBillingMonthAndBillingYearAndIdNot(
			Long flatId, BillType billType, Integer billingMonth, Integer billingYear, Long id);

	List<Bill> findAllByResidentIdOrderByCreatedAtDesc(Long residentId);

	List<Bill> findAllByFlatIdOrderByCreatedAtDesc(Long flatId);

	List<Bill> findAllByPaymentStatusOrderByDueDateAsc(BillPaymentStatus paymentStatus);
}
