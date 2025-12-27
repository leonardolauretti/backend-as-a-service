package br.com.codexlab.baas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.codexlab.baas.dto.LoginRequestDTO;
import br.com.codexlab.baas.dto.LoginResponseDTO;
import br.com.codexlab.baas.dto.RefreshRequestDTO;
import br.com.codexlab.baas.entity.User;
import br.com.codexlab.baas.repository.UserRepository;
import br.com.codexlab.baas.service.TokenService;
import br.com.codexlab.baas.service.TokenService.TokenDetails;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final TokenService tokenService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
        TokenService tokenService,
        UserRepository userRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.tokenService = tokenService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody @Valid LoginRequestDTO data) {
        User user = userRepository.findByEmail(data.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(data.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        TokenDetails accessTokenDetails = tokenService.generateAccessToken(user);
        TokenDetails refreshTokenDetails = tokenService.generateRefreshToken(user);

        return new LoginResponseDTO(accessTokenDetails, refreshTokenDetails);
    }

    @PostMapping("/refresh")
    @Transactional
    public LoginResponseDTO refreshToken(@RequestBody @Valid RefreshRequestDTO data) {
        try {
            User user = tokenService.validateRefreshToken(data.getRefreshToken());
            TokenDetails accessTokenDetails = tokenService.generateAccessToken(user);
            TokenDetails refreshTokenDetails = tokenService.generateRefreshToken(user);

            return new LoginResponseDTO(accessTokenDetails, refreshTokenDetails);
        } catch (TokenService.InvalidRefreshTokenException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid refresh token");
        } catch (TokenService.RefreshTokenExpiredException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token expired");
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while refreshing token");
        }
    }
    
}