package com.carmanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI carManagementOpenAPI() {
        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080");
        localServer.setDescription("Local Development Server");

        Contact contact = new Contact();
        contact.setName("Alia Teto");
        contact.setEmail("aliateto377@gmail.com");

        Info info = new Info()
                .title("Car Management & Fuel Tracking API")
                .version("1.0.0")
                .contact(contact)
                .description("REST API for managing cars and tracking fuel consumption. " +
                        "This system allows users to register cars, add fuel entries, " +
                        "and view fuel consumption statistics.");

        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer));
    }
}