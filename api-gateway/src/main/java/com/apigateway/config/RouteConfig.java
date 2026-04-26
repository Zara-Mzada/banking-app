package com.apigateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r
                    .path("/api/v1/auth/**")
                    .uri("http://localhost:8091"))

                .route("user-register", r -> r
                    .path("/api/v1/users/register")
                    .uri("http://localhost:8092"))

                .route("user-service", r->r
                        .path("/api/v1/users/**")
                        .filters(f->f.filter(jwtFilter))
                        .uri("http://localhost:8092"))

                .route("payment-service", r->r
                        .path("/api/v1/payments/**")
                        .filters(f->f.filter(jwtFilter))
                        .uri("http://localhost:8093"))

                .build();
    }
}
