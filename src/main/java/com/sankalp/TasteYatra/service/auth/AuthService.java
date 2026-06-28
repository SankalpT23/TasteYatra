package com.sankalp.TasteYatra.service.auth;

import com.sankalp.TasteYatra.domain.user.Role;
import com.sankalp.TasteYatra.domain.user.User;
import com.sankalp.TasteYatra.dto.request.auth.LoginRequest;
import com.sankalp.TasteYatra.dto.request.auth.RegisterRequest;
import com.sankalp.TasteYatra.dto.response.AuthResponse;
import com.sankalp.TasteYatra.repository.UserRepository;
import com.sankalp.TasteYatra.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;


    public AuthResponse register(RegisterRequest registerRequest) {
        //Check if Email Already Exists in DB
        Optional<User> user = userRepository.findByEmail(registerRequest.getEmail());
        if (user.isPresent()) {
            throw new RuntimeException("User already exists");
        }
        //Save User
        User saveduser = new User();
        saveduser.setName(registerRequest.getName());
        saveduser.setEmail(registerRequest.getEmail());
        saveduser.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        saveduser.setCreatedAt(java.time.LocalDateTime.now());
        saveduser.setPhone(registerRequest.getPhone());
        saveduser.setRole(Role.CUSTOMER);
        userRepository.save(saveduser);
        //Return Message to User
        AuthResponse authResponse = new AuthResponse();
        authResponse.setName(saveduser.getName());
        authResponse.setRole(saveduser.getRole());
        return authResponse;
    }

    public AuthResponse login(LoginRequest loginRequest) {
        Optional<User> user = userRepository.findByEmail(loginRequest.getEmail());
        if(!user.isPresent()) {
            throw new RuntimeException("User not found");
        }

        if(!passwordEncoder.matches(loginRequest.getPassword(), user.get().getPassword())) {
            throw new RuntimeException("Passwords don't match");
        }

        String s = jwtUtil.generateToken(loginRequest.getEmail());
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(s);
        authResponse.setName(user.get().getName());
        authResponse.setRole(user.get().getRole());
        return authResponse;
    }
}
