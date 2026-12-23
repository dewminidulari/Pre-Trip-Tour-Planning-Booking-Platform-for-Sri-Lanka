package com.ceyloncompass.adminside.model;


import com.ceyloncompass.adminside.enums.AuditAction;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "audit_logs")
public class AuditLog {
    @Id
    private String id;
    private String actorEmail;
    private AuditAction action;
    private String resourceType;
    private String resourceId;
    private String details;

    @CreatedDate
    private Instant createdAt;
}
