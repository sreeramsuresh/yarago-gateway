package com.yarago.gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        log.info("Configuring custom routes for API Gateway");

        return builder.routes()
                // Health check route
                .route("actuator-health", r -> r
                        .path("/actuator/health")
                        .uri("forward:/actuator/health"))
                .build();
    }
}
