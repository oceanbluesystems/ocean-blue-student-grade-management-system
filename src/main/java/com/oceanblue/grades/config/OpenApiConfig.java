package com.oceanblue.grades.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;


@Configuration
public class OpenApiConfig {


    @Bean
    public OpenAPI studentManagementAPI() {

        return new OpenAPI()
                .info(
                    new Info()
                        .title("Ocean Blue Student Grade Management API")
                        .description(
                            "REST API for managing students, grades, CRUD operations, and database communication using Spring Boot and MySQL."
                        )
                        .version("1.0.0")
                );
    }

}