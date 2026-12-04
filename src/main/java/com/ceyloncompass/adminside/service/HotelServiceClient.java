package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.Exception.ServiceUnavailableException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class HotelServiceClient {

    private final RestClient client;

    public HotelServiceClient(@Qualifier("hotelRestClient") RestClient client) {
        this.client = client;
    }

    public String fetchHotels(int page, int size) {
        try {
            return client.get()
                    .uri("/api/v1/hotels?page={page}&size={size}", page, size)
                    .retrieve()
                    .body(String.class);
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Hotel service unavailable", ex);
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
