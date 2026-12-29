package com.klu.lab.day06;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
            .title("WTN Lab & RoutePulse API")
            .version("1.0")
            .description("OpenAPI 3 specification generated with springdoc-openapi"));
    }
}
