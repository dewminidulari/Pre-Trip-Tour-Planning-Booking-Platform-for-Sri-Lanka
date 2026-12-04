package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.SupportAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/support")
@RequiredArgsConstructor
public class SupportAdminController {
    private final SupportAdminService supportAdminService;
    private final AdminAuthorizationService authService;

    @PostMapping("/tickets/{ticketId}/resolve")
    public ApiResponse<Void> resolve(@PathVariable String ticketId, @RequestParam String note) {
        authService.verifyModule("SUPPORT");
        supportAdminService.resolveTicket(ticketId, note);
        return ApiResponse.ok("Ticket resolved", null);
    }
}
