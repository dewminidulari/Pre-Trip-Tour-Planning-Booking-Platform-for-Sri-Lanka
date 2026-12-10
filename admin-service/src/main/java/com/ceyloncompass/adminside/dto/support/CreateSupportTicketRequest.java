package com.ceyloncompass.adminside.dto.support;

import jakarta.validation.constraints.NotBlank;

public record CreateSupportTicketRequest(
        @NotBlank(message = "User ID is required") String userId,
        @NotBlank(message = "Subject is required") String subject,
        @NotBlank(message = "Description is required") String description
) {}
