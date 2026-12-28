package com.library.managment.service;

import com.library.managment.model.dto.auth.*;
import com.library.managment.model.entity.RefreshToken;
import com.library.managment.model.entity.User;
import com.library.managment.model.enums.Role;
import com.library.managment.model.repository.RefreshTokenRepository;
import com.library.managment.model.repository.UserRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.library.managment.restapi.exception.BadRequestException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;
    private final OtpService otpService;


    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username Already Exist.");
        }

        if (userRepository.existsByUsername(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email Already Exist.");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        user.setEmailVerified(false);

        try {
            userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username or email already exists",
                    ex
            );
        }

        return new AuthResponse(
                "Registration is done!",
                user.getUsername(),
                user.getRole().name()
        );
    }

    @Transactional

    public LoginResponse login(
            LoginRequest request
    ) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        String token = jwtService.generateToken(
                user.getUsername(),
                user.getRole().name()
        );

        String refreshToken = refreshTokenService.createRefreshToken(user);
        return new LoginResponse(token, "Bearer");
    }

    @Transactional
    public LoginResponse refresh(RefreshTokenRequest request) {
        RefreshToken refreshToken = refreshTokenService.validateRefreshToken(request.refreshToken());

        User user = refreshTokenService.validateRefreshToken(request.refreshToken());

        String newAccessTokenId = UUID.randomUUID().toString();

        String newAccessToken = jwtService.generateToken(
                user.getUsername(),
                user.getRole().name()
        );

        refreshTokenService.updateAccessTokenId(
                refreshToken,
                newAccessTokenId
        );

        return new LoginResponse(
                newAccessToken,
                "Bearer",
                request.refreshToken()
        );
    }

    public void logout(RefreshTokenRequest request) {
        refreshTokenService.deleteRefreshToken(
                request.refreshToken()
        );
    }

    public void forgotPassword(@Valid ForgotPasswordRequest request) {
    }

    public boolean resetPasswordRequest(@Valid ResetPasswordRequest request) {
    }
}