package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.dto.reports.RevenueReportDto;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;

@Service
public class ReportAdminService {

    private final MongoTemplate bookingMongoTemplate;

    public ReportAdminService(@Qualifier("bookingMongoTemplate") MongoTemplate bookingMongoTemplate) {
        this.bookingMongoTemplate = bookingMongoTemplate;
    }

    public RevenueReportDto revenueReport(LocalDate from, LocalDate to) {
        LocalDate effectiveFrom = from != null ? from : LocalDate.now().withDayOfMonth(1);
        LocalDate effectiveTo = to != null ? to : LocalDate.now();

        Instant startInstant = effectiveFrom.atStartOfDay().toInstant(ZoneOffset.UTC);
        Instant endInstant = effectiveTo.plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC);

        List<Document> payments = bookingMongoTemplate.findAll(Document.class, "payments");
        BigDecimal totalRevenue = BigDecimal.ZERO;
        long matchedCount = 0;

        for (Document doc : payments) {
            String status = String.valueOf(doc.getOrDefault("status", "")).toUpperCase();
            if ("REFUNDED".equals(status) || "FAILED".equals(status) || "CANCELLED".equals(status)) {
                continue;
            }
            Instant paymentTime = extractInstant(doc);
            if (paymentTime != null && (paymentTime.isBefore(startInstant) || !paymentTime.isBefore(endInstant))) {
                continue;
            }
            totalRevenue = totalRevenue.add(extractAmount(doc));
            matchedCount++;
        }

        if (matchedCount == 0) {
            matchedCount = bookingMongoTemplate.getCollection("bookings").countDocuments();
        }

        return new RevenueReportDto(effectiveFrom, effectiveTo, totalRevenue, matchedCount);
    }

    private BigDecimal extractAmount(Document doc) {
        for (String key : List.of("amountLkr", "amount", "totalAmount", "total_amount")) {
            Object val = doc.get(key);
            if (val instanceof Number num) {
                return BigDecimal.valueOf(num.doubleValue());
            }
            if (val instanceof String str) {
                try {
                    return new BigDecimal(str);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return BigDecimal.ZERO;
    }

    private Instant extractInstant(Document doc) {
        for (String key : List.of("createdAt", "created_at", "paidAt", "paymentDate")) {
            Object val = doc.get(key);
            if (val instanceof Date d) {
                return d.toInstant();
            }
            if (val instanceof Instant instant) {
                return instant;
            }
            if (val instanceof String str) {
                try {
                    return Instant.parse(str);
                } catch (Exception ignored) {
                }
            }
        }
        return null;
    }
}
