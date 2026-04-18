package com.reaksmey.weather.service;

import com.reaksmey.weather.cache.WeatherCacheService;
import com.reaksmey.weather.client.OpenMeteoClient;
import com.reaksmey.weather.dto.WeatherResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherService {

    private final OpenMeteoClient openMeteoClient;
    private final WeatherCacheService cacheService;

    public WeatherResponse getWeather(
		double latitude,
		double longitude,
		String current,
		String timezone
	) {

		// check cache
        Optional<WeatherResponse> cached = cacheService.getCachedWeather(latitude, longitude, current, timezone);

        if (cached.isPresent()) {
            log.info("Cache hit for coordinates ({}, {}) within 5km proximity", latitude, longitude);
            return cached.get();
        }

        // fetch
        log.info("Cache miss for coordinates ({}, {}) - fetching", latitude, longitude);
        WeatherResponse response = openMeteoClient.getWeather(latitude, longitude, current, timezone);

        // store in cache
        cacheService.cacheWeather(latitude, longitude, current, timezone, response);

        return response;
    }
}
