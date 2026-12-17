package com.society.community.complaint.repository;

import com.society.community.complaint.entity.Complaint;
import com.society.community.complaint.entity.ComplaintStatus;
import java.util.Collection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

	boolean existsByResidentIdAndFlatIdAndTitleIgnoreCaseAndStatusIn(
			Long residentId, Long flatId, String title, Collection<ComplaintStatus> statuses);

	boolean existsByResidentIdAndFlatIdAndTitleIgnoreCaseAndStatusInAndIdNot(
			Long residentId, Long flatId, String title, Collection<ComplaintStatus> statuses, Long id);
}
