package com.reaksmey.weather.cache;

import com.reaksmey.weather.WeatherResponse;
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
public class WeatherCacheService {

    private final StringRedisTemplate redisTemplate;
    private final JsonMapper jsonMapper;

    @Value("${weather.cache.ttl-minutes:15}")
    private int cacheTtlMinutes;

    @Value("${weather.cache.enabled:true}")
    private boolean cacheEnabled;

    public Optional<WeatherResponse> getCachedWeather(
		double latitude,
		double longitude,
		String current,
		String timezone
	) {

        if (!cacheEnabled) {
            return Optional.empty();
        }

        String cacheKey = GeohashUtil.generateCacheKey(latitude, longitude, current, timezone);
        log.debug("Checking cache for key: {}", cacheKey);

        try {
            String cachedJson = redisTemplate.opsForValue().get(cacheKey);
            if (cachedJson != null) {
                log.debug("Cache hit for key: {}", cacheKey);
                WeatherResponse response = jsonMapper.readValue(cachedJson, WeatherResponse.class);
                return Optional.of(response);
            }
        } catch (Exception e) {
            log.warn("Error reading from cache: {}", e.getMessage());
        }

        return Optional.empty();
    }

    public void cacheWeather(
		double latitude,
		double longitude,
		String current,
		String timezone,
		WeatherResponse response
	) {

        if (!cacheEnabled) {
            return;
        }

        String cacheKey = GeohashUtil.generateCacheKey(latitude, longitude, current, timezone);
        log.debug("Caching weather data for key: {} (TTL: {} minutes)", cacheKey, cacheTtlMinutes);

        try {
            String json = jsonMapper.writeValueAsString(response);
            redisTemplate.opsForValue().set(cacheKey, json, Duration.ofMinutes(cacheTtlMinutes));
        } catch (Exception e) {
            log.warn("Error writing to cache: {}", e.getMessage());
        }
    }

//    public void invalidateCache(
//		double latitude,
//		double longitude,
//		String current,
//		String timezone
//	) {
//
//        String cacheKey = GeohashUtil.generateCacheKey(latitude, longitude, current, timezone);
//        log.debug("Invalidating cache for key: {}", cacheKey);
//
//        try {
//            redisTemplate.delete(cacheKey);
//        } catch (Exception e) {
//            log.warn("Error invalidating cache: {}", e.getMessage());
//        }
//    }
//
//    public String getCacheInfo(double latitude, double longitude, String current, String timezone) {
//        String geohash = GeohashUtil.encode(latitude, longitude);
//        String cacheKey = GeohashUtil.generateCacheKey(latitude, longitude, current, timezone);
//
//        Long ttl = redisTemplate.getExpire(cacheKey);
//
//        return String.format("Geohash: %s, Cache Key: %s, TTL: %d seconds", geohash, cacheKey, ttl != null ? ttl : -2);
//    }
}
