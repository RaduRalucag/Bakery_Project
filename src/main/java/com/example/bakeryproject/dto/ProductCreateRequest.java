package com.example.bakeryproject.dto;

import jakarta.validation.constraints.*;

public record ProductCreateRequest(
        @NotBlank @Size(min = 2, max = 60) String name,
        @Positive double price,
        @NotNull Long bakeryId
) {}
