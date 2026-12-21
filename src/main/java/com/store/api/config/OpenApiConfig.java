package com.store.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI intelStockOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("IntelStock API")
                .description("REST API for IntelStock inventory management system")
                .version("1.0.0"));
    }
}
