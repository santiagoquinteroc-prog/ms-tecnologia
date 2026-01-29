package com.reto.ms_tecnologia.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI tecnologiaOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("ms-tecnologia")
                        .version("v1")
                        .description("API de tecnologías (WebFlux)"));
    }
}


