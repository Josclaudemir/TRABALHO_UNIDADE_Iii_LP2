package com.physicslab.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI physicsLabOpenApi() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("PhysicsLab API")
                                .version("1.0")
                                .description(
                                        "API educacional para ensino de Física"
                                )
                );
    }
}