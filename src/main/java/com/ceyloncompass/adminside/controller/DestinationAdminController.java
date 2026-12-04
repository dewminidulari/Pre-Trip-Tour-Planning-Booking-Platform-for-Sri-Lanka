package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.DestinationAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/destinations")
@RequiredArgsConstructor
public class DestinationAdminController {
    private final DestinationAdminService destinationAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<String> listDestinations(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("DESTINATIONS");
        return ApiResponse.ok("Destinations fetched", destinationAdminService.listDestinations(page, size));
    }
}
