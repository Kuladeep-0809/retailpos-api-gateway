package com.retailpos.gateway.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI retailPosOpenApi() {
        return new OpenAPI().info(new Info().title("Retail POS API Gateway").description("Gateway documentation").version("1.0.0"));
    }
}
