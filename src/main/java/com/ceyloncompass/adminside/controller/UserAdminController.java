package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.UserAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/users")
@RequiredArgsConstructor
public class UserAdminController {
    private final UserAdminService userAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<String> listUsers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("USERS");
        return ApiResponse.ok("Users fetched", userAdminService.listUsers(page, size));
    }

    @PatchMapping("/{userId}/suspension")
    public ApiResponse<Void> setSuspension(@PathVariable String userId, @RequestParam boolean suspended) {
        authService.verifyModule("USERS");
        userAdminService.updateSuspension(userId, suspended);
        return ApiResponse.ok("User suspension updated", null);
    }
}
