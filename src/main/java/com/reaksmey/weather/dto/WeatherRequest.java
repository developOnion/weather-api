package com.reaksmey.weather.dto;

public record WeatherRequest(
	double latitude,
	double longitude,
	String timezone,
	String current
) {
	public WeatherRequest {
		if (current == null) {
			current = "temperature_2m,relative_humidity_2m,apparent_temperature,wind_speed_10m";
		}
	}
}
