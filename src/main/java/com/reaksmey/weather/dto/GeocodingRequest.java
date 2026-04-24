package com.reaksmey.weather.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.boot.context.properties.bind.DefaultValue;

public record GeocodingRequest(
	@NotBlank(message = "City name is required")
	String name,
	@Min(value = 1, message = "Count must be at least 1")
	@Max(value = 10, message = "Count must be at most 10")
	Integer count
) {
	public GeocodingRequest {
		if (count == null) count = 5;
	}
}
