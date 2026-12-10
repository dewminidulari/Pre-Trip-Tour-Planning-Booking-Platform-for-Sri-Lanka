package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.TripAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/trips")
@RequiredArgsConstructor
public class TripAdminController {

    private final TripAdminService tripAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listTrips(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("TRIPS");
        return ApiResponse.ok("Trips fetched", tripAdminService.listTrips(page, size));
    }

    @GetMapping("/{tripId}")
    public ApiResponse<Map<String, Object>> getTrip(@PathVariable String tripId) {
        authService.verifyModule("TRIPS");
        return ApiResponse.ok("Trip details fetched", tripAdminService.getTripDetails(tripId));
    }

    @DeleteMapping("/{tripId}")
    public ApiResponse<Void> deleteTrip(@PathVariable String tripId) {
        authService.verifyModule("TRIPS");
        tripAdminService.deleteTrip(tripId);
        return ApiResponse.ok("Trip deleted", null);
    }
}
