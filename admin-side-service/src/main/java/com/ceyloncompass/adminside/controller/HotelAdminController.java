package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.HotelAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/hotels")
@RequiredArgsConstructor
public class HotelAdminController {

    private final HotelAdminService hotelAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listHotels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String status) {
        authService.verifyModule("HOTELS");
        return ApiResponse.ok("Hotels fetched", hotelAdminService.listHotels(page, size, status));
    }

    @GetMapping("/room-types")
    public ApiResponse<List<Map<String, Object>>> listRoomTypes() {
        authService.verifyModule("HOTELS");
        return ApiResponse.ok("Room types fetched", hotelAdminService.listRoomTypes());
    }

    @GetMapping("/amenities")
    public ApiResponse<List<Map<String, Object>>> listAmenities() {
        authService.verifyModule("HOTELS");
        return ApiResponse.ok("Hotel amenities fetched", hotelAdminService.listAmenities());
    }

    @GetMapping("/{hotelId}")
    public ApiResponse<Map<String, Object>> getHotel(@PathVariable String hotelId) {
        authService.verifyModule("HOTELS");
        return ApiResponse.ok("Hotel details fetched", hotelAdminService.getHotelDetails(hotelId));
    }

    @PatchMapping("/{hotelId}/approval")
    public ApiResponse<Map<String, Object>> updateApproval(
            @PathVariable String hotelId,
            @RequestParam boolean approved) {
        authService.verifyModule("HOTELS");
        return ApiResponse.ok("Hotel approval updated", hotelAdminService.updateApproval(hotelId, approved));
    }

    @DeleteMapping("/{hotelId}")
    public ApiResponse<Void> deleteHotel(@PathVariable String hotelId) {
        authService.verifyModule("HOTELS");
        hotelAdminService.deleteHotel(hotelId);
        return ApiResponse.ok("Hotel deleted", null);
    }
}
