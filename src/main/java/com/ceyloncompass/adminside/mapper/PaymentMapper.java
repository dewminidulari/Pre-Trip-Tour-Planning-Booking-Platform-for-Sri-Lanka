package com.ceyloncompass.adminside.mapper;

import com.ceyloncompass.adminside.dto.payments.AdminPaymentDto;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class PaymentMapper {
    public AdminPaymentDto fromRaw(String id, String bookingId, String status, BigDecimal amountLkr) {
        return new AdminPaymentDto(id, bookingId, status, amountLkr);
    }
}
