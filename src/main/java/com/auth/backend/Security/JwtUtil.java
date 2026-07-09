package com.auth.backend.Security;

import static java.security.KeyRep.Type.SECRET;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final String secret = "mysecretkeyejqwkdjwkdjnqkwdkqnkwddwdwi45jwdwy7ttbwkde";
    private final long expiration = 1000 * 60 * 5;

    private Key getsigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getsigningKey())
                .compact();
    }

    public String extractUsername(String token) {

        return extractClaims(token).getSubject();
    }

    public Date extractExpiration(String token) {

        return extractClaims(token).getExpiration();
    }

    private Claims extractClaims(String token) {

        return Jwts.parserBuilder()

                .setSigningKey(getsigningKey())

                .build()

                .parseClaimsJws(token)

                .getBody();
    }


    public boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    public boolean validateToken(String token, String email) {

        return email.equals(extractUsername(token))
                && !isTokenExpired(token);
    }

}
