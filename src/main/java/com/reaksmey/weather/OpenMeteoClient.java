package com.reaksmey.weather;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * HTTP client interface for Open-Meteo API.
 */
@HttpExchange(url = "https://api.open-meteo.com/v1/forecast", accept = "application/json")
public interface OpenMeteoClient {

	@GetExchange
	WeatherResponse getWeather(
		@RequestParam double latitude,
		@RequestParam double longitude,
		@RequestParam String current,
		@RequestParam String timezone
	);
}
