package com.ceyloncompass.adminside.dto.activities;

public record AdminActivityDto(
        String id,
        String title,
        String location,
        boolean approved
) {
}
