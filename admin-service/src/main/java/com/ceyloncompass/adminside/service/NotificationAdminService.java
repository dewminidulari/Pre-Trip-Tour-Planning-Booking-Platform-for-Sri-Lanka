package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.AdminResourceNotFoundException;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.enums.NotificationType;
import com.ceyloncompass.adminside.model.AdminNotification;
import com.ceyloncompass.adminside.repository.AdminNotificationRepository;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class NotificationAdminService {

    private final AdminNotificationRepository notificationRepository;
    private final MongoTemplate userMongoTemplate;
    private final AuditLogService auditLogService;
    private final AdminAuthorizationService authService;

    public NotificationAdminService(
            AdminNotificationRepository notificationRepository,
            @Qualifier("userMongoTemplate") MongoTemplate userMongoTemplate,
            AuditLogService auditLogService,
            AdminAuthorizationService authService) {
        this.notificationRepository = notificationRepository;
        this.userMongoTemplate = userMongoTemplate;
        this.auditLogService = auditLogService;
        this.authService = authService;
    }

    public List<AdminNotification> listNotifications() {
        return notificationRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public AdminNotification createAndBroadcast(NotificationType type, String title, String message) {
        AdminNotification notification = new AdminNotification();
        notification.setType(type);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setRead(false);

        AdminNotification saved = notificationRepository.save(notification);

        Document userAlert = new Document()
                .append("type", type.name())
                .append("title", title)
                .append("message", message)
                .append("broadcast", true)
                .append("read", false)
                .append("sentBy", authService.currentActor())
                .append("createdAt", Instant.now());
        userMongoTemplate.insert(userAlert, "notifications");

        auditLogService.record(AuditAction.CREATE, "NOTIFICATION", saved.getId(), title);
        return saved;
    }

    public AdminNotification markAsRead(String id) {
        AdminNotification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new AdminResourceNotFoundException("Notification not found: " + id));
        notification.setRead(true);
        return notificationRepository.save(notification);
    }
}
