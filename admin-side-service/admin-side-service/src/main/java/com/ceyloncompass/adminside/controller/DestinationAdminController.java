package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.DestinationAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/destinations")
@RequiredArgsConstructor
public class DestinationAdminController {

    private final DestinationAdminService destinationAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listDestinations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String search) {
        authService.verifyModule("DESTINATIONS");
        return ApiResponse.ok("Destinations fetched", destinationAdminService.listDestinations(page, size, search));
    }

    @GetMapping("/categories")
    public ApiResponse<List<Map<String, Object>>> listCategories() {
        authService.verifyModule("DESTINATIONS");
        return ApiResponse.ok("Destination categories fetched", destinationAdminService.listCategories());
    }

    @GetMapping("/{destinationId}")
    public ApiResponse<Map<String, Object>> getDestination(@PathVariable String destinationId) {
        authService.verifyModule("DESTINATIONS");
        return ApiResponse.ok("Destination fetched", destinationAdminService.getDestinationDetails(destinationId));
    }

    @PostMapping
    public ApiResponse<Map<String, Object>> createDestination(@RequestBody Map<String, Object> payload) {
        authService.verifyModule("DESTINATIONS");
        return ApiResponse.ok("Destination created", destinationAdminService.createDestination(payload));
    }

    @PutMapping("/{destinationId}")
    public ApiResponse<Map<String, Object>> updateDestination(
            @PathVariable String destinationId,
            @RequestBody Map<String, Object> payload) {
        authService.verifyModule("DESTINATIONS");
        return ApiResponse.ok("Destination updated", destinationAdminService.updateDestination(destinationId, payload));
    }

    @DeleteMapping("/{destinationId}")
    public ApiResponse<Void> deleteDestination(@PathVariable String destinationId) {
        authService.verifyModule("DESTINATIONS");
        destinationAdminService.deleteDestination(destinationId);
        return ApiResponse.ok("Destination deleted", null);
    }
}
