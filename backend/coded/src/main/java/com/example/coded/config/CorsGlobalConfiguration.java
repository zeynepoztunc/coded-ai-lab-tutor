package com.example.coded.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.CorsRegistry;
import org.springframework.web.reactive.config.WebFluxConfigurer;

@Configuration
public class CorsGlobalConfiguration implements WebFluxConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Applies CORS to all paths
                .allowedOrigins("http://localhost:3000") // Allows CORS requests from your React app
                .allowedMethods("GET", "POST", "PUT", "DELETE","OPTIONS") // Specifies allowed methods
                .allowedHeaders("*") // Allows all headers
                .allowCredentials(true);
    }

}
