package com.ceyloncompass.adminside.dto.payments;

import java.math.BigDecimal;

public record AdminPaymentDto(
        String id,
        String bookingId,
        String status,
        BigDecimal amountLkr
) {
}
