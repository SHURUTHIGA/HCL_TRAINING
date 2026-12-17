package com.society.society.flat.service;

import com.society.exception.DuplicateResourceException;
import com.society.exception.ResourceNotFoundException;
import com.society.society.flat.dto.FlatRequest;
import com.society.society.flat.dto.FlatResponse;
import com.society.society.flat.entity.Flat;
import com.society.society.flat.repository.FlatRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FlatService {

	private final FlatRepository flatRepository;

	public FlatService(FlatRepository flatRepository) {
		this.flatRepository = flatRepository;
	}

	@Transactional(readOnly = true)
	public List<FlatResponse> findAll() {
		return flatRepository.findAll().stream()
				.map(FlatResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public FlatResponse findById(Long id) {
		return FlatResponse.from(getFlat(id));
	}

	public FlatResponse create(FlatRequest request) {
		if (flatRepository.existsByFlatNumberIgnoreCase(request.flatNumber())) {
			throw new DuplicateResourceException(
					"Flat already exists with number: " + request.flatNumber());
		}
		return FlatResponse.from(flatRepository.save(new Flat(request.flatNumber())));
	}

	public FlatResponse update(Long id, FlatRequest request) {
		Flat flat = getFlat(id);
		if (flatRepository.existsByFlatNumberIgnoreCaseAndIdNot(request.flatNumber(), id)) {
			throw new DuplicateResourceException(
					"Flat already exists with number: " + request.flatNumber());
		}

		flat.setFlatNumber(request.flatNumber());
		return FlatResponse.from(flatRepository.save(flat));
	}

	public void delete(Long id) {
		flatRepository.delete(getFlat(id));
	}

	private Flat getFlat(Long id) {
		return flatRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Flat not found with id: " + id));
	}
}
