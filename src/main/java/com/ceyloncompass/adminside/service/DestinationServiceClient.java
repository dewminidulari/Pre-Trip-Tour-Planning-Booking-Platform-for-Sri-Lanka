package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.Exception.ServiceUnavailableException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class DestinationServiceClient {

    private final RestClient client;

    public DestinationServiceClient(@Qualifier("destinationRestClient") RestClient client) {
        this.client = client;
    }

    public String fetchDestinations(int page, int size) {
        try {
            return client.get()
                    .uri("/api/v1/destinations?page={page}&size={size}", page, size)
                    .retrieve()
                    .body(String.class);
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Destination service unavailable", ex);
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
