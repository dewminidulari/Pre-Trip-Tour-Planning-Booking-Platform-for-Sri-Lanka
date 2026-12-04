package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.dto.dashboard.DashboardSummaryDto;
import com.ceyloncompass.adminside.model.AdminProfile;
import com.ceyloncompass.adminside.repository.AdminProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final AdminProfileRepository adminProfileRepository;
    private final SystemHealthService systemHealthService;

    public DashboardSummaryDto getSummary() {
        long totalAdmins = adminProfileRepository.count();
        long activeAdmins = adminProfileRepository.findAll().stream()
                .filter(AdminProfile::isActive)
                .count();
        Map<String, Boolean> serviceHealth = systemHealthService.checkAllServices();

        return new DashboardSummaryDto(
                null,              // employeeType
                Set.of(),          // visibleModules
                totalAdmins,       // totalUsers
                0L,                // activeBookings
                0L,                // pendingHotelApprovals
                0L,                // activeActivities
                0L,                // activeTransportUnits
                BigDecimal.ZERO,   // grossRevenueLkr
                serviceHealth      // serviceHealth
        );
    }
}