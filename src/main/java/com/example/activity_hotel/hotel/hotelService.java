
package com.example.activity_hotel.hotel;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class hotelService {

    private final hotelRepository hotelRepository;

    public hotelService(hotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // Search hotels by town and dates
    public List<hotelDto> searchHotels(
            String town,
            LocalDate checkIn,
            LocalDate checkOut) {

        if (town == null || town.isBlank()) {
            throw new IllegalArgumentException(
                    "Town is required");
        }

        if (checkIn == null || checkOut == null ||
                !checkOut.isAfter(checkIn)) {

            throw new IllegalArgumentException(
                    "Invalid check-in or check-out dates");
        }

        List<hotelEntity> hotels =
                hotelRepository.searchAvailableHotels(
                        town, checkIn, checkOut);

        return hotels.stream()
                .map(hotel -> new hotelDto(
                        hotel.getId(),
                        hotel.getHotelName(),
                        hotel.getDescription(),
                        hotel.getTown(),
                        hotel.getAddress(),
                        hotel.getPricePerNight(),
                        hotel.getRating(),
                        hotel.getAvailableRooms(),
                        hotel.getImageUrl()
                ))
                .toList();
    }

    // Get all hotels
    public List<hotelEntity> getAllHotels() {

        return hotelRepository.findAll();
    }

    

    // Get hotel by ID
    public hotelEntity getHotelById(String id) {

        return hotelRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Hotel not found"));
    }

   
}
