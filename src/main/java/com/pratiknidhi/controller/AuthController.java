package com.pratiknidhi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.pratiknidhi.dto.LoginRequest;
import com.pratiknidhi.dto.LoginResponse;
import com.pratiknidhi.entity.User;
import com.pratiknidhi.exception.CustomException;
import com.pratiknidhi.repository.UserRepository;
import com.pratiknidhi.security.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        // 🔎 User check
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new CustomException("User not found"));

        // 🔐 Password check
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new CustomException("Invalid password");
        }

        // 🛡 Role safe check
        String roleName = "USER";
        if (user.getRole() != null && user.getRole().getName() != null) {
            roleName = user.getRole().getName();
        }

        // 🎟 Generate token
        String token = jwtUtil.generateToken(
                user.getUsername(),
                roleName
        );

        // 📦 Response
        LoginResponse response = new LoginResponse(
                token,
                user.getUsername(),
                roleName
        );

        return ResponseEntity.ok(response);
    }
}
