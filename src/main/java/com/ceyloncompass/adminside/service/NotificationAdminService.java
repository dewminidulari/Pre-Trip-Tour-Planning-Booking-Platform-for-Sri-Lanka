package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.service.NotificationServiceClient;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.enums.NotificationType;
import com.ceyloncompass.adminside.model.AdminNotification;
import com.ceyloncompass.adminside.repository.AdminNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationAdminService {

    private final AdminNotificationRepository notificationRepository;
    private final NotificationServiceClient notificationServiceClient;
    private final AuditLogService auditLogService;

    public List<AdminNotification> listNotifications() {
        return notificationRepository.findAll();
    }

    public AdminNotification createAndBroadcast(NotificationType type, String title, String message) {
        AdminNotification notification = new AdminNotification();
        notification.setType(type);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setRead(false);

        AdminNotification saved = notificationRepository.save(notification);
        notificationServiceClient.broadcastAlert(title, message);
        auditLogService.record(AuditAction.CREATE, "NOTIFICATION", saved.getId(), title);
        return saved;
    }
}