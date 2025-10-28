package com.authSystem.Security;

import java.util.Collection;
import java.util.Date;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtProvider {

    // ✅ SecretKey object from your string secret
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(
            "ertyuio456789fghjkcvbn#$%^&*(dfghjkvnmertyuio456789fghjkcvbn".getBytes()
    );

    private static final long EXPIRATION = 24 * 60 * 60 * 1000; // 1 day

    // 1️⃣ Generate JWT token
    public String generateToken(Authentication authentication) {
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        return Jwts.builder()
                .setSubject(authentication.getName())  // username/email
                .claim("roles", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(SECRET_KEY)   // ✅ SecretKey used
                .compact();
    }

    // 2️⃣ Extract username/email
    public String getEmailFromToken(String token) {
        Claims claims = parseClaims(token);
        return claims.getSubject();
    }

    // 3️⃣ Extract roles
    public String getRolesFromToken(String token) {
        Claims claims = parseClaims(token);
        return claims.get("roles", String.class);
    }

    // 4️⃣ Validate token
    public boolean validateToken(String token) {
        try {
            Claims claims = parseClaims(token);
            return claims.getExpiration().after(new Date());
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("JWT token expired", e);
        } catch (MalformedJwtException e) {
            throw new RuntimeException("JWT token malformed", e);
        } catch (Exception e) {
            throw new RuntimeException("Invalid JWT token", e);
        }
    }

    // 5️⃣ Helper to parse claims
    private Claims parseClaims(String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)  // ✅ SecretKey used
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
