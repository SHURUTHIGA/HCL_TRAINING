package com.society.community.complaint.service;

import com.society.community.complaint.dto.ComplaintRequest;
import com.society.community.complaint.dto.ComplaintResponse;
import com.society.community.complaint.entity.Complaint;
import com.society.community.complaint.entity.ComplaintStatus;
import com.society.community.complaint.repository.ComplaintRepository;
import com.society.exception.ComplaintStatusConflictException;
import com.society.exception.DuplicateResourceException;
import com.society.exception.InvalidRequestException;
import com.society.exception.ResourceNotFoundException;
import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ComplaintService {

	private static final Set<ComplaintStatus> ACTIVE_STATUSES =
			Set.of(ComplaintStatus.OPEN, ComplaintStatus.IN_PROGRESS);

	private final ComplaintRepository complaintRepository;
	private final ResidentRepository residentRepository;
	private final FlatRepository flatRepository;

	public ComplaintService(ComplaintRepository complaintRepository,
			ResidentRepository residentRepository,
			FlatRepository flatRepository) {
		this.complaintRepository = complaintRepository;
		this.residentRepository = residentRepository;
		this.flatRepository = flatRepository;
	}

	@Transactional(readOnly = true)
	public List<ComplaintResponse> findAll() {
		return complaintRepository.findAll().stream()
				.map(ComplaintResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public ComplaintResponse findById(Long id) {
		return ComplaintResponse.from(getComplaint(id));
	}

	public ComplaintResponse create(ComplaintRequest request) {
		Resident resident = getResident(request.residentId());
		Flat flat = getFlat(request.flatId());
		ComplaintStatus status = request.status() == null ? ComplaintStatus.OPEN : request.status();
		LocalDate createdDate = request.createdDate() == null ? LocalDate.now() : request.createdDate();
		validateResolvedDate(request.resolvedDate(), createdDate);
		validateNotDuplicate(request, status, null);

		Complaint complaint = new Complaint(
				request.title(),
				request.description(),
				resident,
				flat,
				request.category(),
				request.priority(),
				status,
				createdDate,
				request.resolvedDate(),
				request.remarks());
		return ComplaintResponse.from(complaintRepository.save(complaint));
	}

	public ComplaintResponse update(Long id, ComplaintRequest request) {
		Complaint complaint = getComplaint(id);
		ComplaintStatus updatedStatus = request.status() == null ? complaint.getStatus() : request.status();
		validateStatusTransition(complaint.getStatus(), updatedStatus);
		validateResolvedDate(request.resolvedDate(), complaint.getCreatedDate());
		validateNotDuplicate(request, updatedStatus, id);

		complaint.setTitle(request.title());
		complaint.setDescription(request.description());
		complaint.setResident(getResident(request.residentId()));
		complaint.setFlat(getFlat(request.flatId()));
		complaint.setCategory(request.category());
		complaint.setPriority(request.priority());
		complaint.setStatus(updatedStatus);
		complaint.setResolvedDate(request.resolvedDate());
		complaint.setRemarks(request.remarks());
		return ComplaintResponse.from(complaintRepository.save(complaint));
	}

	public void delete(Long id) {
		complaintRepository.delete(getComplaint(id));
	}

	private void validateNotDuplicate(ComplaintRequest request, ComplaintStatus status, Long excludedId) {
		boolean duplicate = ACTIVE_STATUSES.contains(status)
				&& (excludedId == null
						? complaintRepository.existsByResidentIdAndFlatIdAndTitleIgnoreCaseAndStatusIn(
								request.residentId(), request.flatId(), request.title(), ACTIVE_STATUSES)
						: complaintRepository.existsByResidentIdAndFlatIdAndTitleIgnoreCaseAndStatusInAndIdNot(
								request.residentId(), request.flatId(), request.title(), ACTIVE_STATUSES, excludedId));
		if (duplicate) {
			throw new DuplicateResourceException(
					"An active complaint with the same title already exists for this resident and flat.");
		}
	}

	private void validateStatusTransition(ComplaintStatus currentStatus, ComplaintStatus updatedStatus) {
		if (currentStatus == ComplaintStatus.CLOSED && updatedStatus != ComplaintStatus.CLOSED) {
			throw new ComplaintStatusConflictException("A closed complaint cannot be reopened.");
		}
	}

	private void validateResolvedDate(LocalDate resolvedDate, LocalDate createdDate) {
		if (resolvedDate != null && resolvedDate.isBefore(createdDate)) {
			throw new InvalidRequestException("resolvedDate cannot be before createdDate.");
		}
	}

	private Complaint getComplaint(Long id) {
		return complaintRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Complaint not found with id: " + id));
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
