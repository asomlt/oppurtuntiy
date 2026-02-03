package com.linkedin.backend.controller;

import com.linkedin.backend.dto.LoginRequest;
import com.linkedin.backend.dto.LoginResponse;
import com.linkedin.backend.entity.UserAccount;
import com.linkedin.backend.repository.UserAccountRepository;
import com.linkedin.backend.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserAccountRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(
            UserAccountRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        UserAccount user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())
        ) {
            return ResponseEntity.status(401).build();
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getId()
        );

        LoginResponse response = new LoginResponse(
                token,
                user.getId(),
                user.getEmail()
        );

        return ResponseEntity.ok(response);
    }
}
