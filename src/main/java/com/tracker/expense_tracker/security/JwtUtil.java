package com.tracker.expense_tracker.security;


import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secrete;

    @Value("${jwt.expiration}")
    private long expirationMs;

    // Secret key generate
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secrete.getBytes(StandardCharsets.UTF_8));
    }

    //Token generate karo
    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)    // Token mein email store
                .issuedAt(new Date())     // Kab banaya
                .expiration(new Date(System.currentTimeMillis()+expirationMs))   // Kab expire hoga
                .signWith(getSigningKey())  // Sign karo
                .compact();

    }

    //Token sai email nikalo
    public String extractEmail(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    // Token valid hai

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

}
