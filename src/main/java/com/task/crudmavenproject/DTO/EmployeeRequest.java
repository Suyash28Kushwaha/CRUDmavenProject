package com.task.crudmavenproject.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(name = "EmployeeRequest", description = "Payload for creating/updating an employee")
public record EmployeeRequest(
        @NotBlank @Size(max = 50) @Schema(example = "Suyash")
        String firstName,
        @NotBlank @Size(max = 50) @Schema(example = "Kushwaha")
        String lastName,
        @NotBlank @Email @Size(max = 120) @Schema(example = "suyash@example.com")
        String email
) {}
