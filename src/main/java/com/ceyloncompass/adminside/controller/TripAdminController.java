package com.ceyloncompass.adminside.controller;
import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.TripAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/trips")
@RequiredArgsConstructor
public class TripAdminController {
    private final TripAdminService tripAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<String> listTrips(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("TRIPS");
        return ApiResponse.ok("Trips fetched", tripAdminService.listTrips(page, size));
    }
}
