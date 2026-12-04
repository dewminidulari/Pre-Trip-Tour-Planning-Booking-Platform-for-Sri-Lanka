package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.ServiceUnavailableException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PaymentServiceClient {

    private final RestClient client;

    public PaymentServiceClient(@Qualifier("paymentRestClient") RestClient client) {
        this.client = client;
    }

    public String fetchPayments(int page, int size) {
        try {
            return client.get()
                    .uri("/api/v1/payments?page={page}&size={size}", page, size)
                    .retrieve()
                    .body(String.class);
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Payment service unavailable", ex);
        }
    }

    public void refundPayment(String paymentId) {
        try {
            client.post()
                    .uri("/api/v1/payments/{paymentId}/refund", paymentId)
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception ex) {
            throw new ServiceUnavailableException("Payment service unavailable", ex);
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
