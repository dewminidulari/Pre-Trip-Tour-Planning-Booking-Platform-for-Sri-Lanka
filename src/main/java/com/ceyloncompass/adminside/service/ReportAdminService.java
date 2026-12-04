package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.dto.reports.RevenueReportDto;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportAdminService {

    public RevenueReportDto revenueReport(LocalDate from, LocalDate to) {
        LocalDate effectiveFrom = from != null ? from : LocalDate.now().withDayOfMonth(1);
        LocalDate effectiveTo = to != null ? to : LocalDate.now();

        return new RevenueReportDto(
                effectiveFrom,
                effectiveTo,
                BigDecimal.ZERO,
                0L
        );
    }
}
