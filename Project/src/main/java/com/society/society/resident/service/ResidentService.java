package com.society.society.resident.service;

import com.society.exception.DuplicateResourceException;
import com.society.exception.ResourceNotFoundException;
import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import com.society.society.resident.dto.ResidentRequest;
import com.society.society.resident.dto.ResidentResponse;
import com.society.society.resident.entity.Resident;
import com.society.society.resident.repository.ResidentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ResidentService {

	private final ResidentRepository residentRepository;
	private final FlatRepository flatRepository;

	public ResidentService(ResidentRepository residentRepository, FlatRepository flatRepository) {
		this.residentRepository = residentRepository;
		this.flatRepository = flatRepository;
	}

	@Transactional(readOnly = true)
	public Page<ResidentResponse> findAll(Pageable pageable) {
		return residentRepository.findAll(pageable)
				.map(ResidentResponse::from);
	}

	@Transactional(readOnly = true)
	public ResidentResponse findById(Long id) {
		return ResidentResponse.from(getResident(id));
	}

	public ResidentResponse create(ResidentRequest request) {
		if (residentRepository.existsByEmailIgnoreCase(request.email())) {
			throw new DuplicateResourceException("Resident already exists with email: " + request.email());
		}

		Flat flat = getFlat(request.flatId());
		Resident resident = new Resident(request.fullName(), request.email(), request.phone(), flat);
		return ResidentResponse.from(residentRepository.save(resident));
	}

	public ResidentResponse update(Long id, ResidentRequest request) {
		Resident resident = getResident(id);
		if (residentRepository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
			throw new DuplicateResourceException("Resident already exists with email: " + request.email());
		}

		resident.setFullName(request.fullName());
		resident.setEmail(request.email());
		resident.setPhone(request.phone());
		resident.setFlat(getFlat(request.flatId()));
		return ResidentResponse.from(residentRepository.save(resident));
	}

	public void delete(Long id) {
		residentRepository.delete(getResident(id));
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
