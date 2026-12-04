package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.enums.AuditAction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupplierAdminService {

    private final AuditLogService auditLogService;

    public void verifySupplier(String supplierId, boolean approved) {
        String details = "supplierId=" + supplierId + ", approved=" + approved;
        auditLogService.record(AuditAction.UPDATE, "SUPPLIER", supplierId, details);
    }
}
