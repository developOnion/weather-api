package com.reaksmey.weather.client;

import com.reaksmey.weather.dto.GeocodingResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange(url = "https://geocoding-api.open-meteo.com/v1/search", accept = "application/json")
public interface OpenMeteoGeocodingClient {

	@GetExchange
	GeocodingResponse searchCity(
		@RequestParam String name,
		@RequestParam(defaultValue = "5") int count
	);
}
