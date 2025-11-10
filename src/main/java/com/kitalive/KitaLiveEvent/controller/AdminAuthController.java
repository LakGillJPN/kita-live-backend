package com.kitalive.KitaLiveEvent.controller;

import com.kitalive.KitaLiveEvent.dto.AuthRequest;
import com.kitalive.KitaLiveEvent.dto.AuthResponse;
import com.kitalive.KitaLiveEvent.service.AdminAuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/")
@CrossOrigin(origins = "*")
public class AdminAuthController {
    private final AdminAuthService adminAuthService;

    public AdminAuthController(AdminAuthService adminAuthService) {
        this.adminAuthService = adminAuthService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(adminAuthService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(adminAuthService.register(request));
    }
}
