package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.model.AuditLog;
import com.ceyloncompass.adminside.repository.AuditLogRepository;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.utils.PaginationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final AdminAuthorizationService authService;

    public void record(AuditAction action, String resourceType, String resourceId, String details) {
        AuditLog log = new AuditLog();
        log.setActorEmail(authService.currentActor());
        log.setAction(action);
        log.setResourceType(resourceType);
        log.setResourceId(resourceId);
        log.setDetails(details);
        auditLogRepository.save(log);
    }

    public Page<AuditLog> findAll(int page, int size) {
        return auditLogRepository.findAll(PaginationUtils.of(page, size, "createdAt", Sort.Direction.DESC));
    }
}
