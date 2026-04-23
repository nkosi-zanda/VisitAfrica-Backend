package com.paneotech.visitafrica.controller;

import com.paneotech.visitafrica.entity.User;
import com.paneotech.visitafrica.repository.UserRepository;
import com.paneotech.visitafrica.security.JwtUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public AuthController(UserRepository ur, PasswordEncoder pe,
                          JwtUtil jwt, AuthenticationManager am) {
        this.userRepository  = ur;
        this.passwordEncoder = pe;
        this.jwtUtil         = jwt;
        this.authManager     = am;
    }

    // ─── Register ─────────────────────────────────────────────────────────

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse("Email already registered"));
        }
        User user = new User();
        user.setName(req.name());
        user.setEmail(req.email());
        user.setPassword(passwordEncoder.encode(req.password()));
        user.setRole(User.Role.valueOf(req.role().toUpperCase()));
        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(buildTokenResponse(user));
    }

    // ─── Login ────────────────────────────────────────────────────────────

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        try {
            authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email(), req.password())
            );
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorResponse("Invalid email or password"));
        }
        User user = userRepository.findByEmail(req.email()).orElseThrow();
        return ResponseEntity.ok(buildTokenResponse(user));
    }

    // ─── Refresh ──────────────────────────────────────────────────────────

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequest req) {
        if (!jwtUtil.validateToken(req.refreshToken())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorResponse("Invalid refresh token"));
        }
        String email = jwtUtil.extractEmail(req.refreshToken());
        User user = userRepository.findByEmail(email).orElseThrow();
        return ResponseEntity.ok(buildTokenResponse(user));
    }

    // ─── Helper ───────────────────────────────────────────────────────────

    private AuthResponse buildTokenResponse(User user) {
        return new AuthResponse(
            jwtUtil.generateToken(user.getEmail(), user.getRole().name()),
            jwtUtil.generateRefreshToken(user.getEmail()),
            3600,
            new UserDto(user.getId(), user.getName(), user.getEmail(),
                        user.getRole().name(), user.getAvatarUrl(), user.getCreatedAt().toString())
        );
    }

    // ─── Records (DTOs) ───────────────────────────────────────────────────

    public record RegisterRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @Size(min = 8) String password,
        @NotBlank String role
    ) {}

    public record LoginRequest(
        @Email @NotBlank String email,
        @NotBlank String password
    ) {}

    public record RefreshRequest(String refreshToken) {}

    public record AuthResponse(
        String accessToken,
        String refreshToken,
        int expiresIn,
        UserDto user
    ) {}

    public record UserDto(
        Long id, String name, String email,
        String role, String avatarUrl, String createdAt
    ) {}

    public record ErrorResponse(String message) {}
}
