package com.reaksmey.weather;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration(proxyBeanMethods = false)
@ImportHttpServices(WeatherService.class)
public class WeatherConfig {
}
