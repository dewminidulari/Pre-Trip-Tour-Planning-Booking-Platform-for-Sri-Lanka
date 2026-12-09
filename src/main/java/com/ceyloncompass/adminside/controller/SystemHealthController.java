package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.SystemHealthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/system-health")
@RequiredArgsConstructor
public class SystemHealthController {

    private final SystemHealthService systemHealthService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<Map<String, Boolean>> health() {
        authService.verifyModule("HEALTH");
        return ApiResponse.ok("Cluster database health checked", systemHealthService.checkAllServices());
    }
}
