package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.BookingAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/bookings")
@RequiredArgsConstructor
public class BookingAdminController {

    private final BookingAdminService bookingAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listBookings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String status) {
        authService.verifyModule("BOOKINGS");
        return ApiResponse.ok("Bookings fetched", bookingAdminService.listBookings(page, size, status));
    }

    @GetMapping("/{bookingId}")
    public ApiResponse<Map<String, Object>> getBooking(@PathVariable String bookingId) {
        authService.verifyModule("BOOKINGS");
        return ApiResponse.ok("Booking fetched", bookingAdminService.getBookingDetails(bookingId));
    }

    @PatchMapping("/{bookingId}/status")
    public ApiResponse<Map<String, Object>> updateStatus(
            @PathVariable String bookingId,
            @RequestParam String status) {
        authService.verifyModule("BOOKINGS");
        return ApiResponse.ok("Booking status updated", bookingAdminService.updateStatus(bookingId, status));
    }
}
