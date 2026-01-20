package com.login.backend.service;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.Duration;
import java.time.Instant;
import java.util.Set;

@ApplicationScoped
public class JwtTokenService {

    @ConfigProperty(name = "mp.jwt.verify.issuer")
    private String issuer;

    @ConfigProperty(name = "jwt.token.expiration.seconds", defaultValue = "3600")
    private long expirationSeconds;

    public String generateToken(String username, Set<String> roles) {
        Instant now = Instant.now();
        Instant expiry = now.plus(Duration.ofSeconds(expirationSeconds));

        return Jwt.issuer(issuer)
                .subject(username)
                .upn(username)
                .groups(roles)
                .issuedAt(now)
                .expiresAt(expiry)
                .claim("username", username)
                .sign();
    }

    public String generateToken(String username) {
        return generateToken(username, Set.of("user"));
    }

    public long getExpirationSeconds() {
        return expirationSeconds;
    }
}
