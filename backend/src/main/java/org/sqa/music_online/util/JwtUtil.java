package org.sqa.music_online.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SecureDigestAlgorithm;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    // Read JWT secret from environment variable
    private static final String secretKey =
            System.getenv("JWT_SECRET");

    // Token validity: 24 hours
    private static final long ttlMillis =
            1000L * 60 * 60 * 24;

    private static SecretKey getSigningKey() {
        if (secretKey == null ||
                secretKey.getBytes(StandardCharsets.UTF_8).length < 32) {
            throw new IllegalStateException(
                    "JWT_SECRET must contain at least 32 bytes"
            );
        }

        return Keys.hmacShaKeyFor(
                secretKey.getBytes(StandardCharsets.UTF_8)
        );
    }

    /**
     * Generate a signed JWT.
     */
    public static String createJWT(Map<String, Object> claims) {

        SecureDigestAlgorithm<SecretKey, SecretKey> algorithm =
                Jwts.SIG.HS256;

        Date exp = new Date(
                System.currentTimeMillis() + ttlMillis
        );

        return Jwts.builder()
                .claims(claims)
                .expiration(exp)
                .signWith(getSigningKey(), algorithm)
                .compact();
    }

    /**
     * Verify and parse a signed JWT.
     */
    public static Jws<Claims> parseJWT(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token);
    }
}