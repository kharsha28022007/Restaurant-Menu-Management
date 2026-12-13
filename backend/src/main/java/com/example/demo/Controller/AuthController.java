package com.example.demo.Controller;

import com.example.demo.Model.User;
import com.example.demo.Services.AuthService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest request) {
        User user = authService.register(request.username, request.password);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Account created successfully.", "id", user.getId(), "username", user.getUsername()));
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody AuthRequest request) {
        User user = authService.login(request.username, request.password);
        return Map.of("message", "Login successful.", "id", user.getId(), "username", user.getUsername());
    }

    public static class AuthRequest {
        @NotBlank public String username;
        @NotBlank public String password;
    }
}
