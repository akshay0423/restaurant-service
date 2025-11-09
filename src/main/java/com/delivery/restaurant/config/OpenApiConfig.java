package com.delivery.restaurant.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Restaurant & Menu Service API")
                        .version("1.0")
                        .description("API for managing restaurants and their menus.")
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}