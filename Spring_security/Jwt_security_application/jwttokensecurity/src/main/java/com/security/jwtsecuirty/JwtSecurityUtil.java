
package com.security.jwtsecuirty;

import java.util.Date;
import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

@Component
public class JwtSecurityUtil {

    private long currentTime = 3 * 60000;

    private final String secretKey =
    "RanjithaRahul_1456_Rahul_Ranjitha_thatipamula_1924_2004";

    private SecretKey getKey() {
    return Keys.hmacShaKeyFor(
    secretKey.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    // Create JWT
    public String createJwtToken(String username) {

    long now = System.currentTimeMillis();

    return Jwts.builder()
    .subject(username)
    .issuedAt(new Date(now))
    .expiration(new Date(now + currentTime))
    .signWith(getKey(), Jwts.SIG.HS256)
    .compact();
    }

    // Validate token
    public boolean validateJwtToken(String username, String token) {
    try {
    String tokenUsername = getUserNameForToken(token);

    return username.equals(tokenUsername)
    && !tokenExpired(token);

    } catch (Exception e) {
    return false;
    }
    }

    // Get username from token
    public String getUserNameForToken(String token) {

    return Jwts.parser()
    .verifyWith(getKey())
    .build()
    .parseSignedClaims(token)
    .getPayload()
    .getSubject();
    }

    // Check token expiration
    public boolean tokenExpired(String token) {

    Date expiration = Jwts.parser()
    .verifyWith(getKey())
    .build()
    .parseSignedClaims(token)
    .getPayload()
    .getExpiration();

    return expiration.before(new Date());
    }
    
}
