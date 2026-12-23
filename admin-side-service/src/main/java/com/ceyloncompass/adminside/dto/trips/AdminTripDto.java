package com.ceyloncompass.adminside.dto.trips;

public record AdminTripDto(
        String id,
        String title,
        String ownerId,
        String status) {
}
