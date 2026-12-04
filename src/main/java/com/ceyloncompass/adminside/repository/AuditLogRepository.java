package com.ceyloncompass.adminside.repository;

import com.ceyloncompass.adminside.model.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {}