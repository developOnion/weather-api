package com.reaksmey.weather.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GeocodingRequest(
	@NotBlank(message = "City name is required")
	String name,
	@Size(min = 1, max = 10, message = "Count must be between 1 and 10")
	int count
) {
}
