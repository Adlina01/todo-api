package com.example.todo.controller;

import com.example.todo.model.User;
import com.example.todo.repository.UserRepository;
import com.example.todo.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // POST /auth/register
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody User user) {
        Map<String, String> response = new HashMap<>();

        // Check if username already exists
        if (userRepository.existsByUsername(user.getUsername())) {
            response.put("message", "Username already exists!");
            return ResponseEntity.badRequest().body(response);
        }

        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        response.put("message", "User registered successfully!");
        return ResponseEntity.ok(response);
    }

    // POST /auth/login
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody User user) {
        Map<String, String> response = new HashMap<>();

        // Find user by username
        return userRepository.findByUsername(user.getUsername())
                .map(foundUser -> {
                    // Check if password matches
                    if (passwordEncoder.matches(user.getPassword(), foundUser.getPassword())) {
                        String token = jwtUtil.generateToken(foundUser.getUsername());
                        response.put("token", token);
                        return ResponseEntity.ok(response);
                    }
                    response.put("message", "Invalid password!");
                    return ResponseEntity.badRequest().body(response);
                })
                .orElseGet(() -> {
                    response.put("message", "User not found!");
                    return ResponseEntity.badRequest().body(response);
                });
    }
}
