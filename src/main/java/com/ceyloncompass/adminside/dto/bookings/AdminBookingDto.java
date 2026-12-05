package com.ceyloncompass.adminside.dto.bookings;
import java.math.BigDecimal;

public record AdminBookingDto(
        String id,
        String userId,
        String status,
        BigDecimal amountLkr
) {
}
