package com.jwt_security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Jwts.SIG;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtSecurity_util {

    long currentTime = 3 * 60000;
    private final String secretKey = "Rahul_Ranjitha_@@@@@_Thantipamula_Thatiii";

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(
                secretKey.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    // Genarate the token when i login to the user
    public String createSecurityToken(String username) {

        long now = System.currentTimeMillis();
        return Jwts.builder().subject(username)
                .issuedAt(new Date(now))
                .expiration(new Date(now + currentTime))
                .signWith(getSecretKey(), SIG.HS256)
                .compact();
    }

    public boolean validateToken(String username, String token) {
        try {
            String tokenUserName = getUserNameToken(token);
            return username.equals(tokenUserName) && !tokenExpiration(token);
        } catch (Exception e) {
            return false;
        }
    }

    // Get the Username from token
    public String getUserNameToken(String token) {
        return Jwts.parser().verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

    }

    // Check the token expiration time
    public boolean tokenExpiration(String token) {
        Date expiration = Jwts.parser().verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();
        return expiration.before(new Date());
    }
}
