package com.reaksmey.weather.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GeocodingResponse(
	List<LocationResult> results
) {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record LocationResult(
		Long id,
		String name,
		double latitude,
		double longitude,
		String country,
		String admin1,  // State/Province
		String admin2,  // County/District
		Integer population
	) {}
}
