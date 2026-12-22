package com.ceyloncompass.adminside.dto.users;

public record AdminUserSummaryDto(
        String id,
        String email,
        String fullName,
        String role,
        boolean suspended){
}
