package br.com.codexlab.baas.dto;

import java.util.Date;

public class LoginResponseDTO {

    private final String token;
    private final Date createdAt;
    private final Date expiresAt;

    public LoginResponseDTO(String token, Date createdAt, Date expiresAt) {
        this.token = token;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
    }

    public String getToken() {
        return token;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getExpiresAt() {
        return expiresAt;
    }
}
