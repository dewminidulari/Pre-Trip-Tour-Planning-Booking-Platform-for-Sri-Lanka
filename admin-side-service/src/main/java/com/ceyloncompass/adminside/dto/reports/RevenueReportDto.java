package com.ceyloncompass.adminside.dto.reports;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RevenueReportDto (
        LocalDate from,
        LocalDate to,
        BigDecimal totalRevenueLkr,
        long bookingCount){
}
