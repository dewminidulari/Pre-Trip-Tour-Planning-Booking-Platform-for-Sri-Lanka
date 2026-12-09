package com.ceyloncompass.adminside.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "support_tickets")
public class SupportTicket {
    @Id
    private String id;
    private String userId;
    private String subject;
    private String description;
    private String status = "OPEN";
    private String resolutionNote;
    private String resolvedBy;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
