package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.support.CreateSupportTicketRequest;
import com.ceyloncompass.adminside.model.SupportTicket;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.SupportAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/support")
@RequiredArgsConstructor
public class SupportAdminController {

    private final SupportAdminService supportAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping("/tickets")
    public ApiResponse<Page<SupportTicket>> listTickets(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("SUPPORT");
        return ApiResponse.ok("Support tickets loaded", supportAdminService.listTickets(page, size));
    }

    @PostMapping("/tickets")
    public ApiResponse<SupportTicket> createTicket(@Valid @RequestBody CreateSupportTicketRequest request) {
        authService.verifyModule("SUPPORT");
        return ApiResponse.ok("Support ticket created", supportAdminService.createTicket(request));
    }

    @PostMapping("/tickets/{ticketId}/resolve")
    public ApiResponse<SupportTicket> resolve(@PathVariable String ticketId, @RequestParam String note) {
        authService.verifyModule("SUPPORT");
        return ApiResponse.ok("Ticket resolved", supportAdminService.resolveTicket(ticketId, note));
    }
}
