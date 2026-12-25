package com.example.user_side_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "transport_bookings")
public class TransportBooking {
    @Id
    private String id;

    @Indexed
    private String userId;

    private String pickupLocation;
    private String dropoffLocation;
    private LocalDateTime travelDateTime;
    private int passengers;
    private String vehicleType;
    private double estimatedPrice;
    private String specialNote;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;
}
