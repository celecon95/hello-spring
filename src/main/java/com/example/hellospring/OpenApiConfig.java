package com.example.hellospring;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI helloSpringOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("hello-spring API")
                        .description("Minimal Spring Boot 3 REST API")
                        .version("0.0.1"));
    }
}
