package com.example.user_side_service.repository;

import com.example.user_side_service.model.TransportBooking;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TransportBookingRepository extends MongoRepository<TransportBooking, String> {
    List<TransportBooking> findByUserIdOrderByCreatedAtDesc(String userId);
}
