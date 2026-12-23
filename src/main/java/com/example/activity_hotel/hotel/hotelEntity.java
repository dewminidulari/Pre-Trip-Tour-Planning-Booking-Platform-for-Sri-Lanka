
package com.example.activity_hotel.hotel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;




@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "hotels")
public class hotelEntity {

    @Id
    private String id;

    private String hotelName;
    private String description;

    private String town;
    private String address;

    private double pricePerNight;

    private double rating;

    private int availableRooms;

    private String imageUrl;
}
