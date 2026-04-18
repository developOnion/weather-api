package com.reaksmey.weather.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WeatherResponse(
	Double latitude,
	Double longitude,
	Double elevation,
	String timezone,
	String timezone_abbreviation,
	Double utc_offset_seconds,
	Map<String, Object> current,
	Map<String, Object> current_units
) {
}
