package com.society.community.amenity.service;

import com.society.community.amenity.dto.AmenityRequest;
import com.society.community.amenity.dto.AmenityResponse;
import com.society.community.amenity.entity.Amenity;
import com.society.community.amenity.repository.AmenityRepository;
import com.society.exception.DuplicateResourceException;
import com.society.exception.ResourceNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AmenityService {

	private final AmenityRepository amenityRepository;

	public AmenityService(AmenityRepository amenityRepository) {
		this.amenityRepository = amenityRepository;
	}

	@Transactional(readOnly = true)
	public List<AmenityResponse> findAll() {
		return amenityRepository.findAll().stream()
				.map(AmenityResponse::from)
				.toList();
	}

	@Transactional(readOnly = true)
	public AmenityResponse findById(Long id) {
		return AmenityResponse.from(getAmenity(id));
	}

	public AmenityResponse create(AmenityRequest request) {
		if (amenityRepository.existsByNameIgnoreCase(request.name())) {
			throw new DuplicateResourceException("Amenity already exists with name: " + request.name());
		}
		Amenity amenity = new Amenity(
				request.name(),
				request.description(),
				request.location(),
				request.openingTime(),
				request.closingTime(),
				request.capacity(),
				request.bookingRequired(),
				request.active());
		return AmenityResponse.from(amenityRepository.save(amenity));
	}

	public AmenityResponse update(Long id, AmenityRequest request) {
		Amenity amenity = getAmenity(id);
		if (amenityRepository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
			throw new DuplicateResourceException("Amenity already exists with name: " + request.name());
		}

		amenity.setName(request.name());
		amenity.setDescription(request.description());
		amenity.setLocation(request.location());
		amenity.setOpeningTime(request.openingTime());
		amenity.setClosingTime(request.closingTime());
		amenity.setCapacity(request.capacity());
		amenity.setBookingRequired(request.bookingRequired());
		amenity.setActive(request.active());
		return AmenityResponse.from(amenityRepository.save(amenity));
	}

	public void delete(Long id) {
		amenityRepository.delete(getAmenity(id));
	}

	private Amenity getAmenity(Long id) {
		return amenityRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Amenity not found with id: " + id));
	}
}
