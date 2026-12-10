package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.CreateAdminRequest;
import com.ceyloncompass.adminside.dto.auth.AdminAuthResponse;
import com.ceyloncompass.adminside.dto.auth.AdminLoginRequest;
import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.service.AdminAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/auth")
@RequiredArgsConstructor
public class AdminAuthController {

    private final AdminAuthService adminAuthService;

    @PostMapping("/bootstrap")
    public ApiResponse<AdminAuthResponse> bootstrap(@Valid @RequestBody CreateAdminRequest request) {
        return ApiResponse.ok("Initial super admin created", adminAuthService.bootstrapSuperAdmin(request));
    }

    @PostMapping("/login")
    public ApiResponse<AdminAuthResponse> login(@Valid @RequestBody AdminLoginRequest request) {
        return ApiResponse.ok("Login successful", adminAuthService.login(request));
    }

    @GetMapping("/me")
    public ApiResponse<AdminAuthResponse> me() {
        return ApiResponse.ok("Current admin profile loaded", adminAuthService.currentProfile());
    }
}
