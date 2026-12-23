
package com.example.activity_hotel.activity;

public record activityDto(

        String id,
        String activityName,
        String description,
        String town,
        String location,
        double pricePerPerson,
        String duration,
        double rating,
        String imageUrl

) {}
