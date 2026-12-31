package com.bidsphere.bidsphere_backend.dto;
import jakarta.validation.constraints.*;

public record RegisterRequest(

        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email address")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 64,
                message = "Password must contain 8 to 64 characters")
        String password

) {}
