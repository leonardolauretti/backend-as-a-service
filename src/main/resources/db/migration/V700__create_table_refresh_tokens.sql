CREATE TABLE refresh_tokens (
    id BINARY(16) NOT NULL,
    token VARCHAR(512) NOT NULL,
    expiry_date DATETIME NOT NULL,
    user_id BINARY(16),
    PRIMARY KEY (id),
    UNIQUE KEY uk_refresh_token (token),
    CONSTRAINT fk_refresh_token_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);