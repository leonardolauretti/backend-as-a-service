package br.com.codexlab.baas.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;

import br.com.codexlab.baas.entity.RefreshToken;
import br.com.codexlab.baas.entity.User;
import br.com.codexlab.baas.repository.RefreshTokenRepository;
import jakarta.transaction.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

    public static class RefreshTokenExpiredException extends RuntimeException {
        public RefreshTokenExpiredException(String message) {
            super(message);
        }
    }

    public static class InvalidRefreshTokenException extends RuntimeException {
        public InvalidRefreshTokenException(String message) {
            super(message);
        }
    }
    
    @Value("${api.security.access_token.secret}")
    private String accessTokenSecret;

    @Value("${api.security.access_token.ttl}")
    private Long accessTokenTTL;

    @Value("${api.security.refresh_token.secret}")
    private String refreshTokenSecret;

    @Value("${api.security.refresh_token.ttl:604800}")
    private Long refreshTokenTTL;

    private static final String ISSUER = "BAAS_API";

    public record TokenDetails(String token, Instant createdAt, Instant expiresAt) {}

    private final RefreshTokenRepository refreshTokenRepository;

    public TokenService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    // --- Public API

    public TokenDetails generateAccessToken(User user) {
        return createToken(user, accessTokenSecret, accessTokenTTL, "access token");
    }

    public TokenDetails generateRefreshToken(User user) {
        TokenDetails tokenDetails = createToken(user, refreshTokenSecret, refreshTokenTTL, "refresh token");

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setToken(tokenDetails.token());
        refreshToken.setExpiryDate(tokenDetails.expiresAt());
        refreshToken.setUser(user);

        refreshTokenRepository.save(refreshToken);
        
        return tokenDetails;
    }

    public DecodedJWT decodeAccessToken(String token) {
        return verifyToken(token, accessTokenSecret);
    }

    public DecodedJWT decodeRefreshToken(String token) {
        return verifyToken(token, refreshTokenSecret);
    }

    @Transactional
    public User validateRefreshToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token).orElseThrow(
            () -> new InvalidRefreshTokenException("Invalid refresh token")
        );

        if (refreshToken.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(refreshToken);
            throw new RefreshTokenExpiredException("Refresh token expired");
        }

        User user = refreshToken.getUser();
        refreshTokenRepository.delete(refreshToken);
        return user;
    }

    // --- Private Helpers

    private TokenDetails createToken(User user, String secret, Long ttl, String tokenType) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            Instant now = Instant.now().truncatedTo(ChronoUnit.SECONDS);
            Instant expiry = now.plusSeconds(ttl);

            String token = JWT.create()
                    .withIssuer(ISSUER)
                    .withSubject(user.getEmail())
                    .withClaim("id", user.getId().toString())
                    .withIssuedAt(now)
                    .withExpiresAt(expiry)
                    .sign(algorithm);

            return new TokenDetails(token, now, expiry);
        } catch (JWTCreationException exception) {
            // It is often better to use a Logger here instead of System.out.println
            throw new RuntimeException("Error while generating " + tokenType, exception);
        }
    }

    private DecodedJWT verifyToken(String token, String secret) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token);
        } catch (JWTVerificationException exception) {
            // Log this if needed
            return null;
        }
    }
}