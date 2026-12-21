package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.dto.support.CreateSupportTicketRequest;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.model.SupportTicket;
import com.ceyloncompass.adminside.repository.SupportTicketRepository;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.utils.PaginationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupportAdminService {

    private final SupportTicketRepository supportTicketRepository;
    private final AuditLogService auditLogService;
    private final AdminAuthorizationService authService;

    public Page<SupportTicket> listTickets(int page, int size) {
        return supportTicketRepository.findAll(PaginationUtils.of(page, size, "createdAt", Sort.Direction.DESC));
    }

    public SupportTicket createTicket(CreateSupportTicketRequest request) {
        SupportTicket ticket = new SupportTicket();
        ticket.setUserId(request.userId());
        ticket.setSubject(request.subject());
        ticket.setDescription(request.description());
        ticket.setStatus("OPEN");
        SupportTicket saved = supportTicketRepository.save(ticket);
        auditLogService.record(AuditAction.CREATE, "SUPPORT_TICKET", saved.getId(), request.subject());
        return saved;
    }

    public SupportTicket resolveTicket(String ticketId, String resolutionNote) {
        SupportTicket ticket = supportTicketRepository.findById(ticketId).orElseGet(() -> {
            SupportTicket external = new SupportTicket();
            external.setId(ticketId);
            return external;
        });

        ticket.setStatus("RESOLVED");
        ticket.setResolutionNote(resolutionNote);
        ticket.setResolvedBy(authService.currentActor());
        SupportTicket saved = supportTicketRepository.save(ticket);

        auditLogService.record(AuditAction.UPDATE, "SUPPORT_TICKET", ticketId, resolutionNote);
        return saved;
    }
}
