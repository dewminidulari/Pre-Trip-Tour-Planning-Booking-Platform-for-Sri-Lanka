package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.CreateAdminRequest;
import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.model.AdminProfile;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.AdminManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/accounts")
@RequiredArgsConstructor
public class AdminManagementController {
    private final AdminManagementService adminManagementService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<List<AdminProfile>> list() {
        authService.verifyModule("ADMINS");
        return ApiResponse.ok("Admin profiles loaded", adminManagementService.listAdmins());
    }

    @PostMapping
    public ApiResponse<AdminProfile> create(@Valid @RequestBody CreateAdminRequest request) {
        authService.verifyModule("ADMINS");
        return ApiResponse.ok("Admin profile created", adminManagementService.createAdmin(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<AdminProfile> getById(@PathVariable String id) {
        authService.verifyModule("ADMINS");
        return ApiResponse.ok("Admin profile loaded", adminManagementService.getById(id));
    }
}
