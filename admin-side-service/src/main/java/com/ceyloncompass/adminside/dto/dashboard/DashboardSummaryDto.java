package com.ceyloncompass.adminside.dto.dashboard;

import com.ceyloncompass.adminside.enums.EmployeeType;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DashboardSummaryDto(
        EmployeeType employeeType,
        Set<String> visibleModules,
        Long totalUsers,
        Long activeBookings,
        Long pendingHotelApprovals,
        Long activeActivities,
        Long activeTransportUnits,
        BigDecimal grossRevenueLkr,
        Map<String, Boolean> serviceHealth
) {}
