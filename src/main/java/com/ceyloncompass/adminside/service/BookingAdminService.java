package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.AdminResourceNotFoundException;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.utils.MongoQueryHelper;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookingAdminService {

    private final MongoTemplate bookingMongoTemplate;
    private final AuditLogService auditLogService;

    public BookingAdminService(
            @Qualifier("bookingMongoTemplate") MongoTemplate bookingMongoTemplate,
            AuditLogService auditLogService) {
        this.bookingMongoTemplate = bookingMongoTemplate;
        this.auditLogService = auditLogService;
    }

    public PagedResult<Map<String, Object>> listBookings(int page, int size, String status) {
        Query query = new Query();
        if (status != null && !status.isBlank()) {
            query.addCriteria(Criteria.where("status").regex("^" + status.trim() + "$", "i"));
        }
        return MongoQueryHelper.findPage(bookingMongoTemplate, "bookings", query, page, size, false);
    }

    public Map<String, Object> getBookingDetails(String bookingId) {
        Document booking = MongoQueryHelper.findById(bookingMongoTemplate, "bookings", bookingId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Booking not found: " + bookingId));

        Map<String, Object> result = new LinkedHashMap<>(MongoQueryHelper.toMap(booking, false));

        Query itemQuery = new Query(new Criteria().orOperator(
                Criteria.where("bookingId").is(bookingId),
                Criteria.where("booking_id").is(bookingId)
        ));
        List<Map<String, Object>> items = bookingMongoTemplate.find(itemQuery, Document.class, "booking_items")
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
        result.put("items", items);
        return result;
    }

    public Map<String, Object> updateStatus(String bookingId, String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Booking status is required");
        }
        MongoQueryHelper.findById(bookingMongoTemplate, "bookings", bookingId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Booking not found: " + bookingId));

        String normalized = status.trim().toUpperCase();
        Update update = new Update()
                .set("status", normalized)
                .set("updatedAt", Instant.now());

        bookingMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(bookingId)), update, "bookings");
        auditLogService.record(AuditAction.UPDATE, "BOOKING", bookingId, "status=" + normalized);
        return getBookingDetails(bookingId);
    }
}
