package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.enums.NotificationType;
import com.ceyloncompass.adminside.model.AdminNotification;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.NotificationAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/notifications")
@RequiredArgsConstructor
public class NotificationAdminController {

    private final NotificationAdminService notificationAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<List<AdminNotification>> list() {
        authService.verifyModule("NOTIFICATIONS");
        return ApiResponse.ok("Notifications loaded", notificationAdminService.listNotifications());
    }

    @PostMapping("/broadcast")
    public ApiResponse<AdminNotification> broadcast(
            @RequestParam NotificationType type,
            @RequestParam String title,
            @RequestParam String message) {
        authService.verifyModule("NOTIFICATIONS");
        return ApiResponse.ok("Alert broadcast sent", notificationAdminService.createAndBroadcast(type, title, message));
    }

    @PatchMapping("/{id}/read")
    public ApiResponse<AdminNotification> markRead(@PathVariable String id) {
        authService.verifyModule("NOTIFICATIONS");
        return ApiResponse.ok("Notification marked as read", notificationAdminService.markAsRead(id));
    }
}
