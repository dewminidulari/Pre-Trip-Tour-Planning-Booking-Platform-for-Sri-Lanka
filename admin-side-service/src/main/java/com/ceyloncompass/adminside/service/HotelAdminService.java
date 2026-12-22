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
public class HotelAdminService {

    private final MongoTemplate hotelMongoTemplate;
    private final AuditLogService auditLogService;

    public HotelAdminService(
            @Qualifier("hotelMongoTemplate") MongoTemplate hotelMongoTemplate,
            AuditLogService auditLogService) {
        this.hotelMongoTemplate = hotelMongoTemplate;
        this.auditLogService = auditLogService;
    }

    public PagedResult<Map<String, Object>> listHotels(int page, int size, String status) {
        Query query = new Query();
        if (status != null && !status.isBlank()) {
            query.addCriteria(Criteria.where("status").regex("^" + status.trim() + "$", "i"));
        }
        return MongoQueryHelper.findPage(hotelMongoTemplate, "hotels", query, page, size, false);
    }

    public Map<String, Object> getHotelDetails(String hotelId) {
        Document hotel = MongoQueryHelper.findById(hotelMongoTemplate, "hotels", hotelId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Hotel not found: " + hotelId));

        Map<String, Object> result = new LinkedHashMap<>(MongoQueryHelper.toMap(hotel, false));

        Query byHotelId = new Query(new Criteria().orOperator(
                Criteria.where("hotelId").is(hotelId),
                Criteria.where("hotel_id").is(hotelId)
        ));

        result.put("rooms", findRelated("hotel_rooms", byHotelId));
        result.put("images", findRelated("hotel_images", byHotelId));
        result.put("amenityMappings", findRelated("hotel_amenity_mapping", byHotelId));
        result.put("availability", findRelated("room_availability", byHotelId));
        return result;
    }

    public Map<String, Object> updateApproval(String hotelId, boolean approved) {
        MongoQueryHelper.findById(hotelMongoTemplate, "hotels", hotelId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Hotel not found: " + hotelId));

        Update update = new Update()
                .set("approved", approved)
                .set("status", approved ? "APPROVED" : "REJECTED")
                .set("updatedAt", Instant.now());

        hotelMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(hotelId)), update, "hotels");
        auditLogService.record(
                approved ? AuditAction.APPROVE : AuditAction.REJECT,
                "HOTEL",
                hotelId,
                "approved=" + approved
        );
        return getHotelDetails(hotelId);
    }

    public void deleteHotel(String hotelId) {
        MongoQueryHelper.findById(hotelMongoTemplate, "hotels", hotelId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Hotel not found: " + hotelId));

        hotelMongoTemplate.remove(new Query(MongoQueryHelper.idCriteria(hotelId)), "hotels");
        auditLogService.record(AuditAction.DELETE, "HOTEL", hotelId, "Hotel removed by admin");
    }

    public List<Map<String, Object>> listRoomTypes() {
        return hotelMongoTemplate.findAll(Document.class, "room_types")
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
    }

    public List<Map<String, Object>> listAmenities() {
        return hotelMongoTemplate.findAll(Document.class, "hotel_amenities")
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
    }

    private List<Map<String, Object>> findRelated(String collection, Query query) {
        return hotelMongoTemplate.find(query, Document.class, collection)
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
    }
}
