package com.reaksmey.weather.controller;

import com.reaksmey.weather.client.OpenMeteoGeocodingClient;
import com.reaksmey.weather.dto.GeocodingRequest;
import com.reaksmey.weather.dto.GeocodingResponse;
import com.reaksmey.weather.exception.ResourceNotFound;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/geocode")
public class GeocodingController {

	private final OpenMeteoGeocodingClient geocodingClient;

	public GeocodingController(OpenMeteoGeocodingClient geocodingClient) {
		this.geocodingClient = geocodingClient;
	}

	@GetMapping("/search")
	public ResponseEntity<GeocodingResponse> searchCity(@ModelAttribute GeocodingRequest request) {

		GeocodingResponse response = geocodingClient.searchCity(request.name(), request.count());
		if (response.results() == null || response.results().isEmpty()) {
			throw new ResourceNotFound("City not found");
		}

		return ResponseEntity.ok(response);
	}
}
