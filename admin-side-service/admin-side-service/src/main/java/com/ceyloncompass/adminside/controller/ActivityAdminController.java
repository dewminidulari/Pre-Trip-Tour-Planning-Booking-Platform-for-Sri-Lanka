package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.ActivityAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/activities")
@RequiredArgsConstructor
public class ActivityAdminController {

    private final ActivityAdminService activityAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listActivities(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("ACTIVITIES");
        return ApiResponse.ok("Activities fetched", activityAdminService.listActivities(page, size));
    }

    @GetMapping("/{activityId}")
    public ApiResponse<Map<String, Object>> getActivity(@PathVariable String activityId) {
        authService.verifyModule("ACTIVITIES");
        return ApiResponse.ok("Activity fetched", activityAdminService.getActivity(activityId));
    }

    @PostMapping
    public ApiResponse<Map<String, Object>> createActivity(@RequestBody Map<String, Object> payload) {
        authService.verifyModule("ACTIVITIES");
        return ApiResponse.ok("Activity created", activityAdminService.createActivity(payload));
    }

    @PutMapping("/{activityId}")
    public ApiResponse<Map<String, Object>> updateActivity(
            @PathVariable String activityId,
            @RequestBody Map<String, Object> payload) {
        authService.verifyModule("ACTIVITIES");
        return ApiResponse.ok("Activity updated", activityAdminService.updateActivity(activityId, payload));
    }

    @DeleteMapping("/{activityId}")
    public ApiResponse<Void> deleteActivity(@PathVariable String activityId) {
        authService.verifyModule("ACTIVITIES");
        activityAdminService.deleteActivity(activityId);
        return ApiResponse.ok("Activity deleted", null);
    }
}
