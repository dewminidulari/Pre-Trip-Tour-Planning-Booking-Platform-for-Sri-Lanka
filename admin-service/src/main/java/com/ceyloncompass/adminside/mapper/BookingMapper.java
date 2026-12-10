package com.ceyloncompass.adminside.mapper;

import com.ceyloncompass.adminside.dto.bookings.AdminBookingDto;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class BookingMapper {
    public AdminBookingDto fromRaw(String id, String userId, String status, BigDecimal amountLkr) {
        return new AdminBookingDto(id, userId, status, amountLkr);
    }
}
