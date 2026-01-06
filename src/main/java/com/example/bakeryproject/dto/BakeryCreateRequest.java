package com.example.bakeryproject.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BakeryCreateRequest(
        @NotBlank @Size(min = 2, max = 60) String name,
        @NotBlank @Size(min = 5, max = 120) String address
) {}
