package com.sankalp.TasteYatra.controller;

import com.sankalp.TasteYatra.dto.request.auth.LoginRequest;
import com.sankalp.TasteYatra.dto.request.auth.RegisterRequest;
import com.sankalp.TasteYatra.dto.response.AuthResponse;
import com.sankalp.TasteYatra.service.auth.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        AuthResponse register = authService.register(registerRequest);
        return new ResponseEntity<>(register, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        AuthResponse token = authService.login(loginRequest);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }
}
