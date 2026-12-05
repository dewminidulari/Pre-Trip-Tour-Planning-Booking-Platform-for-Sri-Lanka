package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.client.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SystemHealthService {

    private final AuthServiceClient authServiceClient;
    private final BookingServiceClient bookingServiceClient;
    private final HotelServiceClient hotelServiceClient;
    private final ActivityServiceClient activityServiceClient;
    private final DestinationServiceClient destinationServiceClient;
    private final TransportServiceClient transportServiceClient;
    private final TripServiceClient tripServiceClient;
    private final PaymentServiceClient paymentServiceClient;
    private final NotificationServiceClient notificationServiceClient;

    public Map<String, Boolean> checkAllServices() {
        Map<String, Boolean> status = new LinkedHashMap<>();
        status.put("auth-service", authServiceClient.isHealthy());
        status.put("booking-service", bookingServiceClient.isHealthy());
        status.put("hotel-service", hotelServiceClient.isHealthy());
        status.put("activity-service", activityServiceClient.isHealthy());
        status.put("destination-service", destinationServiceClient.isHealthy());
        status.put("transport-service", transportServiceClient.isHealthy());
        status.put("trip-service", tripServiceClient.isHealthy());
        status.put("payment-service", paymentServiceClient.isHealthy());
        status.put("notification-service", notificationServiceClient.isHealthy());
        return status;
    }

    public int healthyCount() {
        return (int) checkAllServices().values().stream().filter(Boolean::booleanValue).count();
    }
}
