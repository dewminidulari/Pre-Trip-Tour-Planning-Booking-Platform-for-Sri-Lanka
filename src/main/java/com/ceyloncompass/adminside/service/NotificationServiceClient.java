package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.ServiceUnavailableException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class NotificationServiceClient {

    private final RestClient client;

    public NotificationServiceClient(@Qualifier("notificationRestClient") RestClient client) {
        this.client = client;
    }

    public void broadcastAlert(String title, String message) {
        try {
            client.post()
                    .uri("/api/v1/notifications/broadcast")
                    .body(new BroadcastPayload(title, message))
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Notification service unavailable", ex);
        }
    }

    public boolean isHealthy() {
        try {
            client.get().uri("/actuator/health").retrieve().toBodilessEntity();
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public record BroadcastPayload(String title, String message) {}
}
