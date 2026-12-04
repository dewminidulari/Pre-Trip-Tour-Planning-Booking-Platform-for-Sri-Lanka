package com.ceyloncompass.adminside.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public final class DateUtils {

    public static final ZoneId COLOMBO_ZONE = ZoneId.of("Asia/Colombo");

    private DateUtils() {}

    public static Instant startOfDayColombo(LocalDate date) {
        return date.atStartOfDay(COLOMBO_ZONE).toInstant();
    }

    public static Instant endOfDayColombo(LocalDate date) {
        return date.plusDays(1).atStartOfDay(COLOMBO_ZONE).minusNanos(1).toInstant();
    }
}
