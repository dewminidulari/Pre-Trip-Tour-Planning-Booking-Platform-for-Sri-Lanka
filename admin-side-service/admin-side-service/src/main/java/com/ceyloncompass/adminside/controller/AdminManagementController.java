package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.CreateAdminRequest;
import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.enums.EmployeeType;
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

    @PatchMapping("/{id}/role")
    public ApiResponse<AdminProfile> updateRole(@PathVariable String id, @RequestParam EmployeeType employeeType) {
        authService.verifyModule("ADMINS");
        return ApiResponse.ok("Admin role updated", adminManagementService.updateRole(id, employeeType));
    }

    @PatchMapping("/{id}/status")
    public ApiResponse<AdminProfile> updateStatus(@PathVariable String id, @RequestParam boolean active) {
        authService.verifyModule("ADMINS");
        return ApiResponse.ok("Admin status updated", adminManagementService.updateStatus(id, active));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable String id) {
        authService.verifyModule("ADMINS");
        adminManagementService.deleteAdmin(id);
        return ApiResponse.ok("Admin profile deleted", null);
    }
}
