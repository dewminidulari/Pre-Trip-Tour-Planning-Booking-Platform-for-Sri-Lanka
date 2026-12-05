package com.ceyloncompass.adminside.dto.hotels;

public record AdminHotelDto(
        String id,
        String name,
        String city,
        boolean approved
) {
}
