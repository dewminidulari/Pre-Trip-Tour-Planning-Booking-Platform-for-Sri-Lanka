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
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class TripAdminService {

    private final MongoTemplate tripMongoTemplate;
    private final AuditLogService auditLogService;

    public TripAdminService(
            @Qualifier("tripMongoTemplate") MongoTemplate tripMongoTemplate,
            AuditLogService auditLogService) {
        this.tripMongoTemplate = tripMongoTemplate;
        this.auditLogService = auditLogService;
    }

    public PagedResult<Map<String, Object>> listTrips(int page, int size) {
        return MongoQueryHelper.findPage(tripMongoTemplate, "trips", new Query(), page, size, false);
    }

    public Map<String, Object> getTripDetails(String tripId) {
        Document trip = MongoQueryHelper.findById(tripMongoTemplate, "trips", tripId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Trip not found: " + tripId));

        Map<String, Object> result = new LinkedHashMap<>(MongoQueryHelper.toMap(trip, false));
        Query byTripId = new Query(new Criteria().orOperator(
                Criteria.where("tripId").is(tripId),
                Criteria.where("trip_id").is(tripId)
        ));

        result.put("members", findRelated("trip_members", byTripId));
        result.put("itineraryDays", findRelated("itinerary_days", byTripId));
        result.put("itineraryItems", findRelated("itinerary_items", byTripId));
        result.put("budgetItems", findRelated("budget_items", byTripId));
        return result;
    }

    public void deleteTrip(String tripId) {
        MongoQueryHelper.findById(tripMongoTemplate, "trips", tripId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Trip not found: " + tripId));

        tripMongoTemplate.remove(new Query(MongoQueryHelper.idCriteria(tripId)), "trips");
        auditLogService.record(AuditAction.DELETE, "TRIP", tripId, "Trip deleted by admin");
    }

    private List<Map<String, Object>> findRelated(String collection, Query query) {
        return tripMongoTemplate.find(query, Document.class, collection)
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
    }
}
