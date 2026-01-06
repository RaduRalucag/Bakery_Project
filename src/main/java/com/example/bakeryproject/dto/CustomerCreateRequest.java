package com.example.bakeryproject.dto;

import jakarta.validation.constraints.*;

public record CustomerCreateRequest(
        @NotBlank @Size(min = 2, max = 60) String name,
        @NotBlank @Email @Size(max = 100) String email
) {}
