package com.gsa.theatre.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI theatreServiceOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("Theatre Management Service API")
                        .version("v1.0.0")
                        .description("""
                                APIs for managing theatres, screens, and seat layouts.
                                Supports theatre onboarding, screen configuration,
                                and seat inventory setup for movie scheduling.
                                """)
                        .contact(new Contact()
                                .name("Platform Engineering Team")
                                .email("support@gsa.com")
                                .url("https://gsa.com"))
                        .license(new License()
                                .name("Internal Use License")
                                .url("https://gsa.com/license"))
                )

                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081")
                                .description("Local Development Server"),

                        new Server()
                                .url("https://api-dev.gsa.com/theatre")
                                .description("Development Environment")

                        // add staging / prod later
                ))

                .externalDocs(new ExternalDocumentation()
                        .description("Theatre Service Documentation")
                        .url("https://gsa.com/docs/theatre-service"));
    }
}
