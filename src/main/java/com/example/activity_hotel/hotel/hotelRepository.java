
package com.example.activity_hotel.hotel;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface hotelRepository
        extends MongoRepository<hotelEntity, String> {

    @Query("{ 'town': { '$regex': ?0, '$options': 'i' }, " +
           "'availableRooms': { '$gt': 0 }, " +
           "'availableFrom': { '$lte': ?1 }, " +
           "'availableTo': { '$gte': ?2 } }")
    List<hotelEntity> searchAvailableHotels(
            String town,
            LocalDate checkIn,
            LocalDate checkOut
    );
}
