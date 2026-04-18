package com.reaksmey.weather.controller;

import com.reaksmey.weather.dto.WeatherRequest;
import com.reaksmey.weather.dto.WeatherResponse;
import com.reaksmey.weather.service.WeatherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {

	private final WeatherService weatherService;

	public WeatherController(WeatherService weatherService) {
		this.weatherService = weatherService;
	}

	@GetMapping
	public ResponseEntity<WeatherResponse> getWeather(@ModelAttribute WeatherRequest request) {
		WeatherResponse weatherResponse = weatherService.getWeather(
			request.latitude(),
			request.longitude(),
			request.current(),
			request.timezone()
		);
		return ResponseEntity.ok(weatherResponse);
	}
}
