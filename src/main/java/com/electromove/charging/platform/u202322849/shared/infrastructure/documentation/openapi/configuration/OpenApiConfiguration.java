package com.electromove.charging.platform.u202322849.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI chargingApi() {
        return new OpenAPI().info(new Info().title("ElectroMove Charging API").version("v1")
                .description("List charging stations and reserve energy for a vehicle. Send Accept-Language: es-PE for Spanish error messages."));
    }
}
