package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.settings.UpdateSettingsRequest;
import com.ceyloncompass.adminside.model.AdminSettings;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.AdminSettingsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/settings")
@RequiredArgsConstructor
public class AdminSettingsController {

    private final AdminSettingsService settingsService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<AdminSettings> getSettings() {
        authService.verifyModule("SETTINGS");
        return ApiResponse.ok("Platform settings loaded", settingsService.getPlatformSettings());
    }

    @PutMapping
    public ApiResponse<AdminSettings> updateSettings(@Valid @RequestBody UpdateSettingsRequest request) {
        authService.verifyModule("SETTINGS");
        return ApiResponse.ok("Platform settings updated", settingsService.updatePlatformSettings(request));
    }
}
