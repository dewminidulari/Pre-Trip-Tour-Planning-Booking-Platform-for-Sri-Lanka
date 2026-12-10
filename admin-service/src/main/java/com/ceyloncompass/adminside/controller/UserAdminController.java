package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.UserAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/users")
@RequiredArgsConstructor
public class UserAdminController {

    private final UserAdminService userAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String search) {
        authService.verifyModule("USERS");
        return ApiResponse.ok("Users fetched", userAdminService.listUsers(page, size, search));
    }

    @GetMapping("/roles")
    public ApiResponse<List<Map<String, Object>>> listRoles() {
        authService.verifyModule("USERS");
        return ApiResponse.ok("Roles fetched", userAdminService.listRoles());
    }

    @GetMapping("/{userId}")
    public ApiResponse<Map<String, Object>> getUser(@PathVariable String userId) {
        authService.verifyModule("USERS");
        return ApiResponse.ok("User fetched", userAdminService.getUserById(userId));
    }

    @PatchMapping("/{userId}/suspension")
    public ApiResponse<Map<String, Object>> setSuspension(
            @PathVariable String userId,
            @RequestParam boolean suspended) {
        authService.verifyModule("USERS");
        return ApiResponse.ok("User suspension updated", userAdminService.updateSuspension(userId, suspended));
    }
}
