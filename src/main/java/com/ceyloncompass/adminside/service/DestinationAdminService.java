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
import java.util.regex.Pattern;

@Service
public class DestinationAdminService {

    private final MongoTemplate destinationMongoTemplate;
    private final AuditLogService auditLogService;

    public DestinationAdminService(
            @Qualifier("destinationMongoTemplate") MongoTemplate destinationMongoTemplate,
            AuditLogService auditLogService) {
        this.destinationMongoTemplate = destinationMongoTemplate;
        this.auditLogService = auditLogService;
    }

    public PagedResult<Map<String, Object>> listDestinations(int page, int size, String search) {
        Query query = new Query();
        if (search != null && !search.isBlank()) {
            String escaped = Pattern.quote(search.trim());
            query.addCriteria(new Criteria().orOperator(
                    Criteria.where("name").regex(escaped, "i"),
                    Criteria.where("province").regex(escaped, "i"),
                    Criteria.where("district").regex(escaped, "i")
            ));
        }
        return MongoQueryHelper.findPage(destinationMongoTemplate, "destinations", query, page, size, false);
    }

    public Map<String, Object> getDestinationDetails(String destinationId) {
        Document doc = MongoQueryHelper.findById(destinationMongoTemplate, "destinations", destinationId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Destination not found: " + destinationId));

        Map<String, Object> result = new LinkedHashMap<>(MongoQueryHelper.toMap(doc, false));
        Query byDestId = new Query(new Criteria().orOperator(
                Criteria.where("destinationId").is(destinationId),
                Criteria.where("destination_id").is(destinationId)
        ));
        List<Map<String, Object>> images = destinationMongoTemplate.find(byDestId, Document.class, "destination_images")
                .stream()
                .map(d -> MongoQueryHelper.toMap(d, false))
                .toList();
        result.put("images", images);
        return result;
    }

    public Map<String, Object> createDestination(Map<String, Object> payload) {
        Document doc = new Document(payload);
        doc.remove("_id");
        doc.remove("id");
        doc.putIfAbsent("createdAt", Instant.now());
        doc.put("updatedAt", Instant.now());

        Document saved = destinationMongoTemplate.insert(doc, "destinations");
        Map<String, Object> mapped = MongoQueryHelper.toMap(saved, false);
        auditLogService.record(AuditAction.CREATE, "DESTINATION", String.valueOf(mapped.get("id")),
                String.valueOf(doc.getOrDefault("name", "Destination")));
        return mapped;
    }

    public Map<String, Object> updateDestination(String destinationId, Map<String, Object> payload) {
        MongoQueryHelper.findById(destinationMongoTemplate, "destinations", destinationId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Destination not found: " + destinationId));

        Update update = new Update().set("updatedAt", Instant.now());
        payload.forEach((k, v) -> {
            if (!"_id".equals(k) && !"id".equals(k)) {
                update.set(k, v);
            }
        });

        destinationMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(destinationId)), update, "destinations");
        auditLogService.record(AuditAction.UPDATE, "DESTINATION", destinationId, "Destination updated");
        return getDestinationDetails(destinationId);
    }

    public void deleteDestination(String destinationId) {
        MongoQueryHelper.findById(destinationMongoTemplate, "destinations", destinationId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Destination not found: " + destinationId));

        destinationMongoTemplate.remove(new Query(MongoQueryHelper.idCriteria(destinationId)), "destinations");
        auditLogService.record(AuditAction.DELETE, "DESTINATION", destinationId, "Destination deleted");
    }

    public List<Map<String, Object>> listCategories() {
        return destinationMongoTemplate.findAll(Document.class, "destination_categories")
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
    }
}
