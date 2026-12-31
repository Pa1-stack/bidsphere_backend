package com.bidsphere.bidsphere_backend.controller;

import com.bidsphere.bidsphere_backend.dto.LoginRequest;
import com.bidsphere.bidsphere_backend.dto.LoginResponse;
import com.bidsphere.bidsphere_backend.dto.RegisterRequest;
import com.bidsphere.bidsphere_backend.dto.RegisterResponse;
import com.bidsphere.bidsphere_backend.service.AuthService;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.register(request));
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }
}