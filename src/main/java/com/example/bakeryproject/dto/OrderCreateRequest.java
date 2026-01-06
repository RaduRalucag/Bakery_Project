package com.example.bakeryproject.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record OrderCreateRequest(
        @NotNull Long customerId,
        @NotNull Long employeeId,
        @NotEmpty @Valid List<OrderItemRequest> items
) {
    public record OrderItemRequest(
            @NotNull Long productId,
            @Min(1) int quantity
    ) {}
}
