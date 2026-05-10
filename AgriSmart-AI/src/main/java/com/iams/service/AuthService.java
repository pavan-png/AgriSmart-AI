package com.iams.service;

import com.iams.dto.AuthRequest;
import com.iams.dto.AuthResponse;
import com.iams.entity.AppUser;
import com.iams.repository.AppUserRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository repository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(AppUserRepository repository) {
        this.repository = repository;
    }

    public AuthResponse register(AuthRequest request) {
        repository.findByEmailIgnoreCase(request.getEmail()).ifPresent(existing -> {
            throw new IllegalArgumentException("Email is already registered.");
        });

        AppUser user = new AppUser();
        user.setFullName(request.getName() == null || request.getName().isBlank() ? "Farmer" : request.getName().trim());
        user.setEmail(request.getEmail().trim().toLowerCase());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setAuthToken(UUID.randomUUID().toString());
        user.setCreatedAt(LocalDateTime.now());

        AppUser saved = repository.save(user);
        return new AuthResponse(saved.getAuthToken(), saved.getFullName(), saved.getEmail());
    }

    public AuthResponse login(AuthRequest request) {
        AppUser user = repository.findByEmailIgnoreCase(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid email or password.");
        }

        user.setAuthToken(UUID.randomUUID().toString());
        AppUser saved = repository.save(user);

        return new AuthResponse(saved.getAuthToken(), saved.getFullName(), saved.getEmail());
    }

    public Optional<AppUser> findByToken(String token) {
        return repository.findByAuthToken(token);
    }
}