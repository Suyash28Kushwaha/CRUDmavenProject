package com.task.crudmavenproject.Config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

import org.springframework.context.annotation.Configuration;
//http://localhost:8080/swagger-ui.html (Swagger UI)
//http://localhost:8080/v3/api-docs (JSON spec).
@OpenAPIDefinition(
        info = @Info(
                title = "Employee Service API",
                version = "v1",
                description = "CRUD over employee_details with soft delete + events auditing",
                contact = @Contact(name="Your Team", email="team@example.com")
        )
)
@Configuration
public class OpenApiConfig {}
