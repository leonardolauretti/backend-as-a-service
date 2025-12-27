package br.com.codexlab.baas.dto;

import java.time.Instant;

import br.com.codexlab.baas.service.TokenService.TokenDetails;

public class LoginResponseDTO {

    private final String refreshToken;
    private final String accessToken;
    private final Instant createdAt;
    private final Instant expiresAt;

    public LoginResponseDTO(TokenDetails accessTokenDetails, TokenDetails refreshTokenDetails) {
        this.refreshToken = refreshTokenDetails.token();
        this.accessToken = accessTokenDetails.token();
        this.createdAt = accessTokenDetails.createdAt();
        this.expiresAt = accessTokenDetails.expiresAt();
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
}
