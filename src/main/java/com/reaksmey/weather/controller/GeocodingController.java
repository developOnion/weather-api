package com.reaksmey.weather.controller;

import com.reaksmey.weather.client.OpenMeteoGeocodingClient;
import com.reaksmey.weather.dto.GeocodingRequest;
import com.reaksmey.weather.dto.GeocodingResponse;
import com.reaksmey.weather.exception.ResourceNotFound;
import com.reaksmey.weather.service.GeocodingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/geocode")
public class GeocodingController {

	private final GeocodingService geocodingService;

	@GetMapping("/search")
	public ResponseEntity<GeocodingResponse> searchCity(@ModelAttribute GeocodingRequest request) {
		GeocodingResponse response = geocodingService.getGeocodingByCity(request.name(), request.count());
		return ResponseEntity.ok(response);
	}
}
