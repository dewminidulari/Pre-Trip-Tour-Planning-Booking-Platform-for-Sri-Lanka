package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.dto.dashboard.DashboardSummaryDto;
import com.ceyloncompass.adminside.enums.EmployeeType;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.utils.MongoQueryHelper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Service
public class DashboardService {

    private final AdminAuthorizationService authService;
    private final SystemHealthService systemHealthService;
    private final ReportAdminService reportAdminService;
    private final MongoTemplate userMongoTemplate;
    private final MongoTemplate bookingMongoTemplate;
    private final MongoTemplate hotelMongoTemplate;
    private final MongoTemplate activityTransportMongoTemplate;

    public DashboardService(
            AdminAuthorizationService authService,
            SystemHealthService systemHealthService,
            ReportAdminService reportAdminService,
            @Qualifier("userMongoTemplate") MongoTemplate userMongoTemplate,
            @Qualifier("bookingMongoTemplate") MongoTemplate bookingMongoTemplate,
            @Qualifier("hotelMongoTemplate") MongoTemplate hotelMongoTemplate,
            @Qualifier("activityTransportMongoTemplate") MongoTemplate activityTransportMongoTemplate) {
        this.authService = authService;
        this.systemHealthService = systemHealthService;
        this.reportAdminService = reportAdminService;
        this.userMongoTemplate = userMongoTemplate;
        this.bookingMongoTemplate = bookingMongoTemplate;
        this.hotelMongoTemplate = hotelMongoTemplate;
        this.activityTransportMongoTemplate = activityTransportMongoTemplate;
    }

    public DashboardSummaryDto getSummary() {
        EmployeeType role = authService.currentEmployeeType();

        Long totalUsers = role.canAccess("USERS")
                ? userMongoTemplate.getCollection("users").countDocuments()
                : null;

        Long activeBookings = role.canAccess("BOOKINGS")
                ? bookingMongoTemplate.getCollection("bookings").countDocuments()
                : null;

        Long pendingHotelApprovals = role.canAccess("HOTELS")
                ? countPendingHotels()
                : null;

        Long activeActivities = role.canAccess("ACTIVITIES")
                ? countCollection(activityTransportMongoTemplate, "activities", "activity")
                : null;

        Long activeTransportUnits = role.canAccess("TRANSPORT")
                ? countCollection(activityTransportMongoTemplate, "transports", "transport", "vehicles", "transport_options")
                : null;

        BigDecimal grossRevenue = role.canAccess("PAYMENTS") || role.canAccess("REPORTS")
                ? reportAdminService.revenueReport(LocalDate.of(2000, 1, 1), LocalDate.now().plusDays(1)).totalRevenueLkr()
                : null;

        Map<String, Boolean> health = role.canAccess("HEALTH")
                ? systemHealthService.checkAllServices()
                : null;

        return new DashboardSummaryDto(
                role,
                role.getAllowedModules(),
                totalUsers,
                activeBookings,
                pendingHotelApprovals,
                activeActivities,
                activeTransportUnits,
                grossRevenue,
                health
        );
    }

    private long countPendingHotels() {
        Query pendingQuery = new Query(new Criteria().orOperator(
                Criteria.where("approved").is(false),
                Criteria.where("status").regex("^PENDING$", "i")
        ));
        return hotelMongoTemplate.count(pendingQuery, "hotels");
    }

    private long countCollection(MongoTemplate template, String defaultName, String... alternatives) {
        String col = MongoQueryHelper.resolveCollection(template, defaultName, alternatives);
        return template.getCollection(col).countDocuments();
    }
}
