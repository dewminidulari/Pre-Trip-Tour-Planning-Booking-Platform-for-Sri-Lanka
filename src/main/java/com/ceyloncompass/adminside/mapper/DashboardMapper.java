package com.ceyloncompass.adminside.mapper;

import com.ceyloncompass.adminside.dto.dashboard.DashboardSummaryDto;
import com.ceyloncompass.adminside.enums.EmployeeType;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Map;

@Component
public class DashboardMapper {
    public DashboardSummaryDto toSummary(
            EmployeeType type, Long totalUsers, Long activeBookings,
            Long pendingHotelApprovals, Long activeActivities, Long activeTransportUnits,
            BigDecimal grossRevenueLkr, Map<String, Boolean> serviceHealth) {
        return new DashboardSummaryDto(
                type, type.getAllowedModules(), totalUsers, activeBookings,
                pendingHotelApprovals, activeActivities, activeTransportUnits,
                grossRevenueLkr, serviceHealth
        );
    }
}