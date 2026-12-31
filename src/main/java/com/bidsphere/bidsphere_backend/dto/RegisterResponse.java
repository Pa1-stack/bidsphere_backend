package com.bidsphere.bidsphere_backend.dto;

import com.bidsphere.bidsphere_backend.enums.Role;

public record RegisterResponse(
        Long id,
        String name,
        String email,
        Role role,
        String message
) {}