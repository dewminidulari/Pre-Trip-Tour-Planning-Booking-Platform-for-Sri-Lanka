package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.TransportAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/transport")
@RequiredArgsConstructor
public class TransportAdminController {

    private final TransportAdminService transportAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listTransport(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("TRANSPORT");
        return ApiResponse.ok("Transport inventory fetched", transportAdminService.listTransport(page, size));
    }

    @GetMapping("/{transportId}")
    public ApiResponse<Map<String, Object>> getTransport(@PathVariable String transportId) {
        authService.verifyModule("TRANSPORT");
        return ApiResponse.ok("Transport unit fetched", transportAdminService.getTransport(transportId));
    }

    @PostMapping
    public ApiResponse<Map<String, Object>> createTransport(@RequestBody Map<String, Object> payload) {
        authService.verifyModule("TRANSPORT");
        return ApiResponse.ok("Transport unit created", transportAdminService.createTransport(payload));
    }

    @PutMapping("/{transportId}")
    public ApiResponse<Map<String, Object>> updateTransport(
            @PathVariable String transportId,
            @RequestBody Map<String, Object> payload) {
        authService.verifyModule("TRANSPORT");
        return ApiResponse.ok("Transport unit updated", transportAdminService.updateTransport(transportId, payload));
    }

    @DeleteMapping("/{transportId}")
    public ApiResponse<Void> deleteTransport(@PathVariable String transportId) {
        authService.verifyModule("TRANSPORT");
        transportAdminService.deleteTransport(transportId);
        return ApiResponse.ok("Transport unit deleted", null);
    }
}
