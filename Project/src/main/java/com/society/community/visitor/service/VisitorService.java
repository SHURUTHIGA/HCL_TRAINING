package com.society.community.visitor.service;

import com.society.community.visitor.dto.VisitorRequest;
import com.society.community.visitor.dto.VisitorResponse;
import com.society.community.visitor.entity.Visitor;
import com.society.community.visitor.entity.VisitorStatus;
import com.society.community.visitor.repository.VisitorRepository;
import com.society.exception.ResourceNotFoundException;
import com.society.exception.VisitorStatusConflictException;
import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VisitorService {

	private final VisitorRepository visitorRepository;
	private final ResidentRepository residentRepository;
	private final FlatRepository flatRepository;

	public VisitorService(VisitorRepository visitorRepository,
			ResidentRepository residentRepository,
			FlatRepository flatRepository) {
		this.visitorRepository = visitorRepository;
		this.residentRepository = residentRepository;
		this.flatRepository = flatRepository;
	}

	@Transactional(readOnly = true)
	public List<VisitorResponse> findAll() {
		return visitorRepository.findAll().stream()
				.map(VisitorResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public VisitorResponse findById(Long id) {
		return VisitorResponse.from(getVisitor(id));
	}

	public VisitorResponse create(VisitorRequest request) {
		Resident resident = getResident(request.residentId());
		Flat flat = getFlat(request.flatId());
		Visitor visitor = new Visitor(
				request.visitorName(),
				request.phoneNumber(),
				request.purpose(),
				resident,
				flat,
				request.visitDate(),
				request.checkInTime(),
				request.checkOutTime(),
				request.status() == null ? VisitorStatus.EXPECTED : request.status(),
				request.remarks());
		return VisitorResponse.from(visitorRepository.save(visitor));
	}

	public VisitorResponse update(Long id, VisitorRequest request) {
		Visitor visitor = getVisitor(id);
		VisitorStatus updatedStatus = request.status() == null ? visitor.getStatus() : request.status();
		if (visitor.getStatus() == VisitorStatus.CHECKED_OUT && updatedStatus == VisitorStatus.CHECKED_IN) {
			throw new VisitorStatusConflictException("A checked-out visitor cannot be checked in again.");
		}

		visitor.setVisitorName(request.visitorName());
		visitor.setPhoneNumber(request.phoneNumber());
		visitor.setPurpose(request.purpose());
		visitor.setResident(getResident(request.residentId()));
		visitor.setFlat(getFlat(request.flatId()));
		visitor.setVisitDate(request.visitDate());
		visitor.setCheckInTime(request.checkInTime());
		visitor.setCheckOutTime(request.checkOutTime());
		visitor.setStatus(updatedStatus);
		visitor.setRemarks(request.remarks());
		return VisitorResponse.from(visitorRepository.save(visitor));
	}

	public void delete(Long id) {
		visitorRepository.delete(getVisitor(id));
	}

	private Visitor getVisitor(Long id) {
		return visitorRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Visitor not found with id: " + id));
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
