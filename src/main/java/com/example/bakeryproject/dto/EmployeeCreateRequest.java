package com.example.bakeryproject.dto;

import jakarta.validation.constraints.*;

public record EmployeeCreateRequest(
        @NotBlank @Size(min = 2, max = 60) String name,
        @NotBlank @Size(min = 2, max = 30) String role,
        @NotNull Long bakeryId
) {}
