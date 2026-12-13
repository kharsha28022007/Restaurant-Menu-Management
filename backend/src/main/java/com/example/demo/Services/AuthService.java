package com.example.demo.Services;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository) { this.userRepository = userRepository; }

    public User register(String username, String password) {
        String cleanName = username == null ? "" : username.trim();
        if (cleanName.isBlank() || password == null || password.length() < 6)
            throw new IllegalArgumentException("Username is required and password must be at least 6 characters.");
        if (userRepository.existsByUsername(cleanName))
            throw new IllegalArgumentException("Username already exists.");
        return userRepository.save(new User(cleanName, encoder.encode(password)));
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username == null ? "" : username.trim())
            .orElseThrow(() -> new IllegalArgumentException("Invalid username or password."));
        if (password == null || !encoder.matches(password, user.getPassword()))
            throw new IllegalArgumentException("Invalid username or password.");
        return user;
    }
}
