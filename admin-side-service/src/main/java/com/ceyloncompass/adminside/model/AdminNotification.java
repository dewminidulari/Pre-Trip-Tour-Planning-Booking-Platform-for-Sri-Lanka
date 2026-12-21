package com.ceyloncompass.adminside.model;


import com.ceyloncompass.adminside.enums.NotificationType;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "admin_notifications")
public class AdminNotification {
    @Id
    private String id;
    private NotificationType type;
    private String title;
    private String message;
    private boolean read;

    @CreatedDate
    private Instant createdAt;
}
