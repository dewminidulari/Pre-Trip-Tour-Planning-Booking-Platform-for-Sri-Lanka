package com.example.user_side_service.controller;

import com.example.user_side_service.dto.TransportBookingRequest;
import com.example.user_side_service.model.TransportBooking;
import com.example.user_side_service.service.TransportBookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transport-bookings")
@RequiredArgsConstructor
public class TransportBookingController {
    private final TransportBookingService transportBookingService;

    @PostMapping
    public ResponseEntity<TransportBooking> createBooking(
            @Valid @RequestBody TransportBookingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(transportBookingService.createBooking(request));
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<TransportBooking> getBooking(@PathVariable String bookingId) {
        return ResponseEntity.ok(transportBookingService.getBooking(bookingId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TransportBooking>> getUserBookings(@PathVariable String userId) {
        return ResponseEntity.ok(transportBookingService.getBookingsForUser(userId));
    }

    @PatchMapping("/{bookingId}/cancel")
    public ResponseEntity<TransportBooking> cancelBooking(@PathVariable String bookingId) {
        return ResponseEntity.ok(transportBookingService.cancelBooking(bookingId));
    }
}
