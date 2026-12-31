package com.bidsphere.bidsphere_backend.dto;


public record LoginResponse(
        String email,
        String role,
        String accessToken,
        String tokenType,
        String message
) {}