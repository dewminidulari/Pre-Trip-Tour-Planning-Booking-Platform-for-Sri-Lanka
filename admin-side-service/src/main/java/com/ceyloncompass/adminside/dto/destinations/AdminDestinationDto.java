package com.ceyloncompass.adminside.dto.destinations;

public record AdminDestinationDto(
        String id,
        String name,
        String province,
        boolean active
) {
}
