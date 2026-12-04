package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.BookingAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/bookings")
@RequiredArgsConstructor
public class BookingAdminController {
    private final BookingAdminService bookingAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<String> listBookings(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("BOOKINGS");
        return ApiResponse.ok("Bookings fetched", bookingAdminService.listBookings(page, size));
    }
}
