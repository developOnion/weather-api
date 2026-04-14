package com.reaksmey.weather;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class WeatherRequest {

	double latitude;
	double longitude;
	String timezone;
	String current = "temperature_2m,relative_humidity_2m,apparent_temperature,wind_speed_10m";
}
