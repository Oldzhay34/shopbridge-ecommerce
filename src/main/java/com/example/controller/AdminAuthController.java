package com.example.controller;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.model.Admin;
import com.example.repository.AdminRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminAuthController {

    private final AdminRepository adminRepository;

    public AdminAuthController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        Admin admin = adminRepository
                .findByEmailAndPassword(request.email(), request.password())
                .orElseThrow(() -> new RuntimeException("Invalid admin credentials"));

        return ResponseEntity.ok(
                new LoginResponse(
                        admin.getId(),
                        admin.getUsername(),
                        admin.getEmail(),
                        "admin"
                )
        );
    }
}
