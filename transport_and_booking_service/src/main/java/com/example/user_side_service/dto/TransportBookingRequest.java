package com.example.user_side_service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransportBookingRequest {
    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Pickup location is required")
    @Size(max = 150, message = "Pickup location must be at most 150 characters")
    private String pickupLocation;

    @NotBlank(message = "Drop-off location is required")
    @Size(max = 150, message = "Drop-off location must be at most 150 characters")
    private String dropoffLocation;

    @NotNull(message = "Travel date and time are required")
    @Future(message = "Travel date and time must be in the future")
    private LocalDateTime travelDateTime;

    @Min(value = 1, message = "At least one passenger is required")
    private int passengers;

    @NotBlank(message = "Vehicle type is required")
    private String vehicleType;

    @DecimalMin(value = "0.0", message = "Estimated price cannot be negative")
    private double estimatedPrice;

    @Size(max = 500, message = "Special note must be at most 500 characters")
    private String specialNote;
}
