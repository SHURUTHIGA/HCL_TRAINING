package com.society.society.flat.dto;

import com.society.society.flat.entity.Flat;
import java.time.LocalDateTime;

public record FlatResponse(
		Long id,
		String flatNumber,
		LocalDateTime createdAt,
		LocalDateTime updatedAt) {

	public static FlatResponse from(Flat flat) {
		return new FlatResponse(flat.getId(), flat.getFlatNumber(), flat.getCreatedAt(), flat.getUpdatedAt());
	}
}
