package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.service.AuthServiceClient;
import com.ceyloncompass.adminside.enums.AuditAction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAdminService {

    private final AuthServiceClient authServiceClient;
    private final AuditLogService auditLogService;

    public String listUsers(int page, int size) {
        return authServiceClient.fetchUsers(page, size);
    }

    public void setSuspension(String userId, boolean suspended) {
        authServiceClient.setUserSuspension(userId, suspended);
        String details = "userId=" + userId + ", suspended=" + suspended;
        auditLogService.record(AuditAction.UPDATE, "USER", userId, details);
    }

    public void updateSuspension(String userId, boolean suspended) {
        setSuspension(userId, suspended);
    }
}
