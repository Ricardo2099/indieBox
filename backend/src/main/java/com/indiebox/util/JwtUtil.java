package com.indiebox.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

        private static final byte[] SECRET_KEY =
            "indiebox-super-secret-key-for-jwt-signing-2026".getBytes(StandardCharsets.UTF_8);
        private static final Key SIGNING_KEY = Keys.hmacShaKeyFor(SECRET_KEY);
    private static final long EXPIRATION_TIME_MS = 60 * 60 * 1000;

    public String generarToken(String email) {
        Date ahora = new Date();
        Date expiracion = new Date(ahora.getTime() + EXPIRATION_TIME_MS);

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(ahora)
                .setExpiration(expiracion)
            .signWith(SIGNING_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extraerEmail(String token) {
        Claims claims = Jwts.parserBuilder()
            .setSigningKey(SIGNING_KEY)
            .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }
}
