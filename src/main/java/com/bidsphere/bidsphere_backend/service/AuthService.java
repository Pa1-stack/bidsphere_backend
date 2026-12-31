package com.bidsphere.bidsphere_backend.service;


import com.bidsphere.bidsphere_backend.dto.LoginRequest;
import com.bidsphere.bidsphere_backend.dto.LoginResponse;
import com.bidsphere.bidsphere_backend.dto.RegisterRequest;
import com.bidsphere.bidsphere_backend.dto.RegisterResponse;
import com.bidsphere.bidsphere_backend.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import com.bidsphere.bidsphere_backend.dto.RegisterRequest;
import com.bidsphere.bidsphere_backend.dto.RegisterResponse;
import com.bidsphere.bidsphere_backend.entity.User;
import com.bidsphere.bidsphere_backend.enums.Role;
import com.bidsphere.bidsphere_backend.exception.EmailAlreadyExistsException;
import com.bidsphere.bidsphere_backend.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public RegisterResponse register(RegisterRequest request) {

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {

            throw new EmailAlreadyExistsException(
                    "Email is already registered"
            );
        }

        User user = new User();

        user.setName(request.name());
        user.setEmail(email);

        user.setPassword(
                passwordEncoder.encode(request.password())
        );

        user.setRole(Role.SELLER);
        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                "Seller registered successfully"
        );
    }

    public LoginResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(

                        new UsernamePasswordAuthenticationToken(
                                request.email().trim()
                                        .toLowerCase(Locale.ROOT),
                                request.password()
                        )
                );

        // Generate JWT after successful authentication
        String token = jwtService.generateToken(authentication);

        return new LoginResponse(

                authentication.getName(),

                authentication.getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority(),

                token,

                "Bearer",

                "Login successful"
        );
    }
}
