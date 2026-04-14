package com.reaksmey.weather.config;

import com.reaksmey.weather.OpenMeteoClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration(proxyBeanMethods = false)
@ImportHttpServices(OpenMeteoClient.class)
public class HttpClientConfig {
}
