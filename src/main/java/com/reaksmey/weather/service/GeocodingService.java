package com.reaksmey.weather.service;

import com.reaksmey.weather.client.OpenMeteoGeocodingClient;
import com.reaksmey.weather.dto.GeocodingResponse;
import com.reaksmey.weather.exception.ResourceNotFound;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeocodingService {
	private final OpenMeteoGeocodingClient geocodingClient;
	private final GeocodingCacheService geocodingCacheService;

	public GeocodingResponse getGeocodingByCity(String city, int count) {

		Optional<GeocodingResponse> cachedResponse = geocodingCacheService.getCachedGeocoding(city, count);
		if (cachedResponse.isPresent()) {
			log.info("Cache hit for city: {}", city);
			return cachedResponse.get();
		}

		log.info("Cache miss for city: {} - fetching data", city);
		GeocodingResponse citiesFound = geocodingClient.searchCity(city, count);
		if (citiesFound.results() == null || citiesFound.results().isEmpty()) {
			throw new ResourceNotFound("City not found");
		}

		geocodingCacheService.cacheGeocoding(city, count, citiesFound);
		return citiesFound;
	}
}
