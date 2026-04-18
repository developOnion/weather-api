package com.reaksmey.weather.config;

import com.reaksmey.weather.client.OpenMeteoClient;
import com.reaksmey.weather.client.OpenMeteoGeocodingClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration(proxyBeanMethods = false)
@ImportHttpServices({OpenMeteoClient.class, OpenMeteoGeocodingClient.class})
public class HttpClientConfig {
}
