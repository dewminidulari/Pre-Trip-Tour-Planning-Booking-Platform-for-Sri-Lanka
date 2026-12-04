package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.ActivityAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/activities")
@RequiredArgsConstructor
public class ActivityAdminController {
    private final ActivityAdminService activityAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<String> listActivities(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("ACTIVITIES");
        return ApiResponse.ok("Activities fetched", activityAdminService.listActivities(page, size));
    }
}
