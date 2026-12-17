package com.society.society.flat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FlatRequest(
		@NotBlank @Size(max = 30) String flatNumber) {
}
