package com.reaksmey.weather;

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
			request.getLatitude(),
			request.getLongitude(),
			request.getCurrent(),
			request.getTimezone()
		);
		return ResponseEntity.ok(weatherResponse);
	}
}
