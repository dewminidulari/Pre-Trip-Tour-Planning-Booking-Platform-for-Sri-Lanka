package com.ceyloncompass.adminside.enums;

import java.util.Set;

public enum EmployeeType {
    SUPER_ADMIN(Set.of("USERS", "TRIPS", "HOTELS", "ACTIVITIES", "DESTINATIONS", "TRANSPORT", "BOOKINGS", "PAYMENTS", "SUPPLIERS", "SUPPORT", "REPORTS", "NOTIFICATIONS", "ADMINS", "AUDIT_LOGS", "HEALTH")),
    HOTEL_MANAGER(Set.of("HOTELS", "SUPPLIERS", "BOOKINGS")),
    ACTIVITY_MANAGER(Set.of("ACTIVITIES", "DESTINATIONS", "BOOKINGS")),
    TRANSPORT_MANAGER(Set.of("TRANSPORT", "TRIPS", "BOOKINGS")),
    DESTINATION_MANAGER(Set.of("DESTINATIONS", "TRIPS")),
    FINANCE_MANAGER(Set.of("PAYMENTS", "BOOKINGS", "REPORTS")),
    SUPPORT_MANAGER(Set.of("SUPPORT", "USERS", "BOOKINGS", "NOTIFICATIONS"));

    private final Set<String> allowedModules;

    EmployeeType(Set<String> allowedModules) {
        this.allowedModules = allowedModules;
    }

    public Set<String> getAllowedModules() {
        return allowedModules;
    }

    public boolean canAccess(String module) {
        return this == SUPER_ADMIN || allowedModules.contains(module);
    }
}
