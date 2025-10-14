package com.abdelwahab.fitnessapp.security;

import com.abdelwahab.fitnessapp.models.userModels.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class JWTServiceImp implements JWTServiceInterface {
    @Value("${jwt.secret}")
    private String secretKey;
    @Value("${jwt.expiration}")
    private long validityInMilliseconds;

    private Key getKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    @Override
    public String generateToken(User user) {
        try {
            Map<String, Object> claims = new HashMap<>();
            claims.put("userId", user.getUserID());
            claims.put("userName", user.getUserName());
            claims.put("email", user.getEmail());
            claims.put("userRole", user.getUserRole());
            return Jwts.builder().setSubject(String.valueOf(user.getUserID()))
                    .setClaims(claims)
                    .setIssuedAt(java.util.Date.from(java.time.Instant.now()))
                    .setExpiration(java.util.Date.from(java.time.Instant.now().plusMillis(validityInMilliseconds)))
                    .signWith(getKey(), SignatureAlgorithm.HS256)
                    .compact();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public User parseToken(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(getKey()).build()
                .parseClaimsJws(token).getBody();

        UUID userId = (claims.get("userId") instanceof UUID) ? (UUID) claims.get("userId")
                : ((UUID) claims.get("userId"));

        return new User(
                userId,
                (String) claims.get("username"),
                (String) claims.get("email"),
                (String) claims.get("name"),
                (String) claims.get("role")
        );
    }

    @Override
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
