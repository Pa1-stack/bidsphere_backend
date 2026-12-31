package com.bidsphere.bidsphere_backend.filter;


import com.bidsphere.bidsphere_backend.service.JwtService;
import io.jsonwebtoken.JwtException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication
        .UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;

import org.springframework.security.core.context
        .SecurityContextHolder;

import org.springframework.security.core.userdetails.*;
import org.springframework.security.web.authentication
        .WebAuthenticationDetailsSource;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
        System.out.println("JWT Filter Executed");
        String authHeader =
                request.getHeader("Authorization");

        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {

            String username =
                    jwtService.extractUsername(token);
            System.out.println("Username: " + username);

            if (username != null &&
                    SecurityContextHolder.getContext()
                            .getAuthentication() == null) {

                UserDetails userDetails =
                        userDetailsService
                                .loadUserByUsername(username);
                System.out.println("Authorities: " +
                        userDetails.getAuthorities());

                System.out.println("Token Valid: " +
                        jwtService.isTokenValid(token, userDetails));

                boolean valid = jwtService.isTokenValid(token, userDetails);

                System.out.println("Token Valid: " + valid);

                if (valid) {

                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    auth.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    System.out.println("Auth Object Created: " + (auth != null));

                    System.out.println("Authenticated: " +
                            auth.isAuthenticated());

                    SecurityContext context =
                            SecurityContextHolder.createEmptyContext();

                    context.setAuthentication(auth);

                    System.out.println("Local Context Authentication: " +
                            (context.getAuthentication() != null));

                    SecurityContextHolder.setContext(context);

                    System.out.println("Holder Context Authentication: " +
                            (SecurityContextHolder.getContext()
                                    .getAuthentication() != null));

                    System.out.println("Context Strategy: " +
                            SecurityContextHolder.getContextHolderStrategy()
                                    .getClass().getName());
                }
            }

        } catch (JwtException |
                 IllegalArgumentException |
                 UsernameNotFoundException ex) {

            System.out.println("JWT Error: " + ex.getMessage());

            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}