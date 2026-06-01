package com.finopsportal.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${security.jwt.secrets:}")
    private String jwtSecretsProp; // comma-separated secrets, first is current signing key

    @Value("${security.jwt.expirationMs}")
    private long jwtExpirationMs;

    private java.util.List<Key> getSigningKeys() {
        java.util.List<Key> keys = new java.util.ArrayList<>();
        if (jwtSecretsProp != null && !jwtSecretsProp.isBlank()) {
            for (String s : jwtSecretsProp.split(",")) {
                keys.add(Keys.hmacShaKeyFor(s.trim().getBytes()));
            }
        }
        return keys;
    }

    private Key getCurrentSigningKey() {
        java.util.List<Key> keys = getSigningKeys();
        if (!keys.isEmpty()) return keys.get(0);
        // fallback to default weak key - in prod this should be configured
        return Keys.hmacShaKeyFor("ReplaceThisWithASecureSecretKey".getBytes());
    }

    public String generateToken(String username, java.util.List<String> roles) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + jwtExpirationMs);
        return Jwts.builder()
            .setSubject(username)
            .claim("roles", roles)
            .setIssuedAt(now)
            .setExpiration(expiry)
            .signWith(getCurrentSigningKey(), SignatureAlgorithm.HS256)
            .compact();
    }

    public String getUsernameFromToken(String token) {
        for (Key k : getSigningKeys()) {
            try {
                return Jwts.parserBuilder().setSigningKey(k).build().parseClaimsJws(token).getBody().getSubject();
            } catch (Exception e) {
                // try next key
            }
        }
        // try default
        try {
            return Jwts.parserBuilder().setSigningKey(getCurrentSigningKey()).build().parseClaimsJws(token).getBody().getSubject();
        } catch (Exception ex) {
            throw ex;
        }
    }

    @SuppressWarnings("unchecked")
    public java.util.List<String> getRolesFromToken(String token) {
        for (Key k : getSigningKeys()) {
            try {
                Object claim = Jwts.parserBuilder().setSigningKey(k).build().parseClaimsJws(token).getBody().get("roles");
                if (claim instanceof java.util.List) return (java.util.List<String>) claim;
            } catch (Exception e) {}
        }
        try {
            Object claim = Jwts.parserBuilder().setSigningKey(getCurrentSigningKey()).build().parseClaimsJws(token).getBody().get("roles");
            if (claim instanceof java.util.List) return (java.util.List<String>) claim;
        } catch (Exception ex) {}
        return java.util.Collections.emptyList();
    }
}
