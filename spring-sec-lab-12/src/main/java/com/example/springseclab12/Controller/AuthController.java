package com.example.springseclab12.Controller;

import com.example.springseclab12.Api.ApiResponse;
import com.example.springseclab12.Model.User;
import com.example.springseclab12.Repository.AuthRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        authRepository.save(user);
        return ResponseEntity.status(200).body(new ApiResponse("User registered"));
    }

    @GetMapping("/login")
    public ResponseEntity<?> login() {
        return ResponseEntity.status(200).body(new ApiResponse("Logged in"));
    }
}