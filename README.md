# Weather API Documentation

## Overview

A Spring Boot REST API service that provides weather data and geocoding functionality using the Open-Meteo API. The service features Redis caching for improved performance and reduced external API calls.

**Base URL:** `https://weather-1-0-lgm0.onrender.com`

**Content-Type:** `application/json`

---

## Endpoints

### 1. Get Weather Data

Retrieves current weather data for a specific location.

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/weather` | Get weather data by coordinates |

#### Query Parameters

| Parameter | Type | Required | Default | Description |
|-----------|------|----------|---------|-------------|
| `latitude` | `double` | Yes | - | Latitude of the location (-90 to 90) |
| `longitude` | `double` | Yes | - | Longitude of the location (-180 to 180) |
| `timezone` | `string` | Yes | - | Timezone (e.g., `America/New_York`, `Europe/London`) |
| `current` | `string` | No | `temperature_2m,relative_humidity_2m,apparent_temperature,wind_speed_10m` | Comma-separated list of weather variables |

#### Available Weather Variables

| Variable | Description | Unit |
|----------|-------------|------|
| `temperature_2m` | Air temperature at 2 meters above ground | °C |
| `relative_humidity_2m` | Relative humidity at 2 meters above ground | % |
| `apparent_temperature` | Apparent temperature (feels like) | °C |
| `wind_speed_10m` | Wind speed at 10 meters above ground | km/h |
| `wind_direction_10m` | Wind direction at 10 meters above ground | ° |
| `wind_gusts_10m` | Wind gusts at 10 meters above ground | km/h |
| `pressure_msl` | Atmospheric pressure at mean sea level | hPa |
| `precipitation` | Total precipitation | mm |
| `rain` | Rain from large scale weather systems | mm |
| `showers` | Showers from convective precipitation | mm |
| `snowfall` | Snowfall | cm |
| `cloud_cover` | Total cloud cover | % |
| `visibility` | Horizontal visibility | meters |

#### Example Request

```bash
curl "https://weather-1-0-lgm0.onrender.com/weather?latitude=40.7128&longitude=-74.0060&timezone=America/New_York&current=temperature_2m,relative_humidity_2m"
```

#### Example Response (200 OK)

```json
{
  "latitude": 40.7128,
  "longitude": -74.006,
  "elevation": 10.0,
  "timezone": "America/New_York",
  "timezone_abbreviation": "EST",
  "utc_offset_seconds": -18000,
  "current": {
    "time": "2025-01-15T14:30:00",
    "interval": 900,
    "temperature_2m": 15.2,
    "relative_humidity_2m": 65
  },
  "current_units": {
    "temperature_2m": "°C",
    "relative_humidity_2m": "%"
  }
}
```

#### Response Fields

| Field | Type | Description |
|-------|------|-------------|
| `latitude` | `number` | Latitude of the requested location |
| `longitude` | `number` | Longitude of the requested location |
| `elevation` | `number` | Elevation of the location in meters |
| `timezone` | `string` | Timezone identifier |
| `timezone_abbreviation` | `string` | Short timezone abbreviation |
| `utc_offset_seconds` | `number` | UTC offset in seconds |
| `current` | `object` | Current weather values with timestamps |
| `current_units` | `object` | Units for each weather variable |

---

### 2. Search City (Geocoding)

Search for cities by name to get their coordinates and metadata.

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/geocode/search` | Search for cities by name |

#### Query Parameters

| Parameter | Type | Required | Default | Description |
|-----------|------|----------|---------|-------------|
| `name` | `string` | Yes | -       | City name to search for |
| `count` | `integer` | No | 5       | Maximum number of results (1-10) |

#### Example Request

```bash
curl "https://weather-1-0-lgm0.onrender.com/geocode/search?name=London&count=3"
```

#### Example Response (200 OK)

```json
{
  "results": [
    {
      "id": 2643743,
      "name": "London",
      "latitude": 51.5074,
      "longitude": -0.1278,
      "country": "United Kingdom",
      "admin1": "England",
      "admin2": "Greater London",
      "population": 8961989
    },
    {
      "id": 4517009,
      "name": "London",
      "latitude": 39.8864,
      "longitude": -83.4482,
      "country": "United States",
      "admin1": "Ohio",
      "admin2": "Madison County",
      "population": 10079
    }
  ]
}
```

#### Response Fields

| Field | Type | Description |
|-------|------|-------------|
| `results` | `array` | List of matching locations |
| `results[].id` | `integer` | Unique location identifier |
| `results[].name` | `string` | City name |
| `results[].latitude` | `number` | Latitude coordinate |
| `results[].longitude` | `number` | Longitude coordinate |
| `results[].country` | `string` | Country name |
| `results[].admin1` | `string` | State or Province |
| `results[].admin2` | `string` | County or District |
| `results[].population` | `integer` | City population (if available) |

---

## Error Responses

### Error Response Format

All errors follow this JSON structure:

```json
{
  "error": "Error message describing what went wrong"
}
```

### HTTP Status Codes

| Status Code | Description | Scenario |
|-------------|-------------|----------|
| `200` | OK | Request successful |
| `400` | Bad Request | Missing required parameters or invalid input |
| `404` | Not Found | City not found (geocoding endpoint) |
| `500` | Internal Server Error | Unexpected server error |

### Error Examples

#### 404 - City Not Found

```bash
curl "https://weather-1-0-lgm0.onrender.com/geocode/search?name=NonExistentCityXYZ"
```

Response:
```json
{
  "error": "City not found"
}
```

#### 400 - Missing Required Parameter

```bash
curl "https://weather-1-0-lgm0.onrender.com/weather?latitude=40.7128"
```

Response:
```json
{
  "error": "Required request parameter 'longitude' is not present"
}
```

#### 400 - Invalid Count Parameter

```bash
curl "https://weather-1-0-lgm0.onrender.com/geocode/search?name=London&count=20"
```

Response:
```json
{
  "error": "Count must be between 1 and 10"
}
```

---

## Caching

The API implements Redis caching to improve performance and reduce calls to the external Open-Meteo API.

### Weather Cache

Caches weather data responses based on geographic proximity.

| Property | Value |
|----------|-------|
| **Key Format** | `{geohash}:{current}:{timezone}` |
| **Geohash Precision** | 5 characters (~5km radius) |
| **Cacheable Endpoint** | `GET /weather` |

### Geocoding Cache

Caches city search results by city name and result count.

| Property | Value |
|----------|-------|
| **Key Format** | `geocoding:{city}:count:{count}` |
| **Key Example** | `geocoding:london:count:5` |
| **Cacheable Endpoint** | `GET /geocode/search` |

### Configuration

Both caches share the same TTL and can be disabled together via configuration.

| Property | Default | Description |
|----------|---------|-------------|
| `weather.cache.ttl-minutes` | `30`    | Cache TTL for both weather and geocoding |
| `weather.cache.enabled` | `true`  | Enable or disable caching entirely |



