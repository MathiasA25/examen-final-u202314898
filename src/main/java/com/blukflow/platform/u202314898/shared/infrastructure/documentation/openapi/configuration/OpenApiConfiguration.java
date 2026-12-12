package com.blukflow.platform.u202314898.shared.infrastructure.documentation.openapi.configuration;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI bulkFlowOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Alicorp BulkFlow Platform API")
                .description("RESTful API for managing material silos and dispatch orders.")
                .version("v1.0.0")
                .contact(new Contact().name("Mathias Joaquin Acuache Lucas")));
    }
}