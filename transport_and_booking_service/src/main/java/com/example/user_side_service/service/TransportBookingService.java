package com.example.user_side_service.service;

import com.example.user_side_service.dto.TransportBookingRequest;
import com.example.user_side_service.model.TransportBooking;
import com.example.user_side_service.repository.TransportBookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class TransportBookingService {
    private final TransportBookingRepository repository;

    public TransportBooking createBooking(TransportBookingRequest request) {
        if (request.getPickupLocation().trim().equalsIgnoreCase(request.getDropoffLocation().trim())) {
            throw new IllegalArgumentException("Pickup and drop-off locations must be different");
        }

        Instant now = Instant.now();
        TransportBooking booking = TransportBooking.builder()
                .userId(request.getUserId().trim())
                .pickupLocation(request.getPickupLocation().trim())
                .dropoffLocation(request.getDropoffLocation().trim())
                .travelDateTime(request.getTravelDateTime())
                .passengers(request.getPassengers())
                .vehicleType(request.getVehicleType().trim())
                .estimatedPrice(request.getEstimatedPrice())
                .specialNote(request.getSpecialNote() == null ? "" : request.getSpecialNote().trim())
                .status("PENDING")
                .createdAt(now)
                .updatedAt(now)
                .build();

        return repository.save(booking);
    }

    public TransportBooking getBooking(String bookingId) {
        return repository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Transport booking not found: " + bookingId));
    }

    public List<TransportBooking> getBookingsForUser(String userId) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("User ID is required");
        }
        return repository.findByUserIdOrderByCreatedAtDesc(userId.trim());
    }

    public TransportBooking cancelBooking(String bookingId) {
        TransportBooking booking = getBooking(bookingId);
        if ("COMPLETED".equals(booking.getStatus())) {
            throw new IllegalArgumentException("A completed booking cannot be cancelled");
        }
        if ("CANCELLED".equals(booking.getStatus())) {
            return booking;
        }
        booking.setStatus("CANCELLED");
        booking.setUpdatedAt(Instant.now());
        return repository.save(booking);
    }
}
