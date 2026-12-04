package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.TransportAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/transport")
@RequiredArgsConstructor
public class TransportAdminController {
    private final TransportAdminService transportAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<String> listTransport(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("TRANSPORT");
        return ApiResponse.ok("Transport inventory fetched", transportAdminService.listTransport(page, size));
    }
}
