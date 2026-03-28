package com.example.application_service.config;

//public class SwaggerConfig {
//}
//
//package com.yourapp.config;


import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.security.*;
import io.swagger.v3.oas.models.servers.Server;   // 👈 ADD THIS
import org.springframework.context.annotation.*;

import java.util.List;  // 👈 ADD THIS

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()

                // ✅ IMPORTANT: FORCE GATEWAY URL
                .servers(List.of(
                        new Server().url("http://localhost:8080")
                ))

                .info(new Info()
                        .title("Notification Service API") // change per service
                        .version("1.0")
                        .description("Notification microservice APIs"))

                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))

                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}