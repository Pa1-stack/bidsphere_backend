package com.bidsphere.bidsphere_backend.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;

import org.springframework.security.core.userdetails.UserDetails;

import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey getSigningKey() {

        byte[] keyBytes =
                Decoders.BASE64.decode(secretKey);

        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(
            Authentication authentication) {

        String role = authentication.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        long currentTime = System.currentTimeMillis();

        return Jwts.builder()

                .subject(authentication.getName())

                .claim("role", role)

                .issuedAt(new Date(currentTime))

                .expiration(
                        new Date(currentTime + expiration)
                )

                .signWith(
                        getSigningKey(),
                        Jwts.SIG.HS256
                )

                .compact();
    }
    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public <T> T extractClaim(
            String token,
            Function<Claims, T> claimsResolver) {

        Claims claims = extractAllClaims(token);

        return claimsResolver.apply(claims);
    }
    public String extractUsername(String token) {

        return extractClaim(token, Claims::getSubject);
    }
    public Date extractExpiration(String token) {

        return extractClaim(token, Claims::getExpiration);
    }

    public String extractRole(String token) {

        return extractClaim(
                token,
                claims -> claims.get("role", String.class)
        );
    }

    public boolean isTokenExpired(String token) {

        try {

            return extractExpiration(token)
                    .before(new Date());

        } catch (io.jsonwebtoken.ExpiredJwtException ex) {

            return true;
        }
    }

    public boolean isTokenValid(
            String token,
            UserDetails userDetails) {

        try {

            Claims claims = extractAllClaims(token);

            String username = claims.getSubject();

            Date expiration = claims.getExpiration();

            return userDetails.getUsername().equals(username)
                    && expiration != null
                    && expiration.after(new Date())
                    && userDetails.isEnabled()
                    && userDetails.isAccountNonLocked()
                    && userDetails.isAccountNonExpired()
                    && userDetails.isCredentialsNonExpired();

        } catch (JwtException | IllegalArgumentException ex) {

            return false;
        }
    }
}