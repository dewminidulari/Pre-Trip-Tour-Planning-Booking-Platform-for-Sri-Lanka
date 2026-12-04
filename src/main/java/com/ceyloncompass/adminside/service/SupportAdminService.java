package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.enums.AuditAction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupportAdminService {

    private final AuditLogService auditLogService;

    public void resolveTicket(String ticketId, String resolutionNote) {
        auditLogService.record(AuditAction.UPDATE, "SUPPORT_TICKET", ticketId, resolutionNote);
    }
}
