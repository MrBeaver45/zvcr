package com.example.zvcr.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API управления книгами — Проект ZVCR")
                        .version("1.0.0")
                        .description("RESTful API для управления каталогом книг с автоматической интерактивной документацией Swagger UI.")
                        .contact(new Contact()
                                .name("Паращинець Андрій")
                                .email("student@example.com")));
    }
}