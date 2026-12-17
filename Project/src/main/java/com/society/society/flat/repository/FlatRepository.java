package com.society.society.flat.repository;

import com.society.society.flat.entity.Flat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlatRepository extends JpaRepository<Flat, Long> {

	boolean existsByFlatNumberIgnoreCase(String flatNumber);

	boolean existsByFlatNumberIgnoreCaseAndIdNot(String flatNumber, Long id);
}
