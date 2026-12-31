package com.bidsphere.bidsphere_backend.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest (
        @NotBlank(message = "product name is required")

        String name,

        @Size(max = 255, message = "description is too long")
        String description,

        @NotBlank(message = "category is required")
        String category,

        @NotNull(message = "price is required")
        @Positive(message = "price must be greater than 0")
        @Digits(integer = 10, fraction = 2)
        BigDecimal price
    ){ }
