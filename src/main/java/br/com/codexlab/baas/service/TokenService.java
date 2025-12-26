package br.com.codexlab.baas.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String generateToken(String username) {
        try {
            var algorithm = com.auth0.jwt.algorithms.Algorithm.HMAC256(secret);
            return com.auth0.jwt.JWT.create()
                .withIssuer("baas")
                .withSubject(username)
                .withExpiresAt(java.time.Instant.now().plusSeconds(3600))
                .sign(algorithm);
        } catch (Exception e) {
            throw new RuntimeException("Error generating token", e);
        }
    }

    public String validateTokenAndGetSubject(String token) {
        try {
            var algorithm = com.auth0.jwt.algorithms.Algorithm.HMAC256(secret);
            var verifier = com.auth0.jwt.JWT.require(algorithm)
                .withIssuer("baas")
                .build();
            var decodedJWT = verifier.verify(token);
            return decodedJWT.getSubject();
        } catch (Exception e) {
            throw new RuntimeException("Invalid token", e);
        }
    }

    public String extractClaimString(String token, String claimName) {
        try {
            var algorithm = com.auth0.jwt.algorithms.Algorithm.HMAC256(secret);
            var verifier = com.auth0.jwt.JWT.require(algorithm)
                .withIssuer("baas")
                .build();
            var decodedJWT = verifier.verify(token);
            return decodedJWT.getClaim(claimName).asString();
        } catch (Exception e) {
            throw new RuntimeException("Error extracting claim", e);
        }
    }
}
