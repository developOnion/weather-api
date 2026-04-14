package com.reaksmey.weather.cache;

import ch.hsr.geohash.GeoHash;
import lombok.experimental.UtilityClass;

@UtilityClass
public class GeohashUtil {

	// 5kmx5km grid cells
    public static final int DEFAULT_PRECISION = 5;

    public static final String CACHE_KEY_PREFIX = "weather:geohash:";

	// computes a geohash string for the given coordinates
    public static String encode(double latitude, double longitude) {
        return GeoHash.geoHashStringWithCharacterPrecision(latitude, longitude, DEFAULT_PRECISION);
    }
    public static String encode(double latitude, double longitude, int precision) {
        return GeoHash.geoHashStringWithCharacterPrecision(latitude, longitude, precision);
    }

    // generates a redis cache key for weather data based on coordinates
    public static String generateCacheKey(double latitude, double longitude) {
        return CACHE_KEY_PREFIX + encode(latitude, longitude);
    }

    public static String generateCacheKey(
		double latitude,
		double longitude,
		String current,
		String timezone
	) {

        String baseKey = encode(latitude, longitude);
        String paramsHash = String.valueOf((current + timezone).hashCode());

        return CACHE_KEY_PREFIX + baseKey + ":" + paramsHash;
    }
}
