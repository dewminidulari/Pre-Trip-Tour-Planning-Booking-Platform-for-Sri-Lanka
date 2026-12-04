package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.ServiceUnavailableException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class AuthServiceClient {

    private final RestClient client;

    public AuthServiceClient(@Qualifier("authRestClient") RestClient client) {
        this.client = client;
    }

    public String fetchUsers(int page, int size) {
        try {
            return client.get()
                    .uri("/api/v1/users?page={page}&size={size}", page, size)
                    .retrieve()
                    .body(String.class);
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Auth service unavailable", ex);
        }
    }

    public void setUserSuspension(String userId, boolean suspended) {
        try {
            client.patch()
                    .uri("/api/v1/users/{userId}/suspension?suspended={suspended}", userId, suspended)
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Auth service unavailable", ex);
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
}
