package com.reaksmey.weather.service;

import com.reaksmey.weather.dto.GeocodingResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

import java.time.Duration;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeocodingCacheService {

	private final StringRedisTemplate redisTemplate;
	private final JsonMapper jsonMapper;

	@Value("${weather.cache.ttl-minutes:15}")
	private int cacheTtlMinutes;

	@Value("${weather.cache.enabled:true}")
	private boolean cacheEnabled;

	public Optional<GeocodingResponse> getCachedGeocoding(String city, int count) {

		if (!cacheEnabled) {
			return Optional.empty();
		}

		String cacheKey = generateCacheKey(city, count);
		log.debug("Checking cache for key: {}", cacheKey);

		try {
			String cachedJson = redisTemplate.opsForValue().get(cacheKey);
			if (cachedJson != null) {
				log.debug("Cache hit for key: {}", cacheKey);
				GeocodingResponse response = jsonMapper.readValue(cachedJson, GeocodingResponse.class);
				return Optional.of(response);
			}
		} catch (Exception e) {
			log.warn("Error reading from cache: {}", e.getMessage());
		}

		return Optional.empty();
	}

	public void cacheGeocoding(String city, int count, GeocodingResponse response) {

		if (!cacheEnabled) {
			return;
		}

		String cacheKey = generateCacheKey(city, count);
		log.debug("Caching geocoding result for key: {}", cacheKey);

		try {
			String json = jsonMapper.writeValueAsString(response);
			redisTemplate.opsForValue().set(cacheKey, json, Duration.ofMinutes(cacheTtlMinutes));
		} catch (Exception e) {
			log.warn("Error writing to cache: {}", e.getMessage());
		}
	}

	private String generateCacheKey(String city, int count) {
		city = city.toLowerCase().trim();
		return "geocoding:" + city + ":count:" + count;
	}
}
