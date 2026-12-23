package com.ceyloncompass.adminside.repository;

import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.model.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
    Page<AuditLog> findByAction(AuditAction action, Pageable pageable);
}
