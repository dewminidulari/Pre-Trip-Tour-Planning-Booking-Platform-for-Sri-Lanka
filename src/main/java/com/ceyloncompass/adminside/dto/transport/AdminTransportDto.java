package com.ceyloncompass.adminside.dto.transport;

public record AdminTransportDto(
        String id,
        String operator,
        String vehicleType,
        boolean active
) {
}
