
package com.example.activity_hotel.hotel;

import java.util.List;

public record hotelDto(

        String id,
        String hotelName,
        String description,
        String town,
        String address,
        double pricePerNight,
        double rating,
        int availableRooms,
        String imageUrl

) {}
