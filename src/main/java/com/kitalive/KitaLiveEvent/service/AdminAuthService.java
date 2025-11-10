package com.kitalive.KitaLiveEvent.service;

import com.kitalive.KitaLiveEvent.dto.AuthRequest;
import com.kitalive.KitaLiveEvent.dto.AuthResponse;
import com.kitalive.KitaLiveEvent.model.Admin;
import com.kitalive.KitaLiveEvent.repository.AdminRepository;
import com.kitalive.KitaLiveEvent.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminAuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminAuthService(AuthenticationManager authenticationManager, JwtUtil jwtUtil,
            AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse login(AuthRequest req) {
        Admin admin = adminRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!passwordEncoder.matches(req.getPassword(), admin.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtUtil.generateToken(req.getEmail());
        return new AuthResponse(token, "Bearer");
    }

    public AuthResponse register(AuthRequest req) {
        if (adminRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        Admin admin = Admin.builder()
                .email(req.getEmail())
                .name(req.getName())
                .password(passwordEncoder.encode(req.getPassword()))
                .build();

        adminRepository.save(admin);

        String token = jwtUtil.generateToken(req.getEmail());
        return new AuthResponse(token, "Bearer");
    }
}
