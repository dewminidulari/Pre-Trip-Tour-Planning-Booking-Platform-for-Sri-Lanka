package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.AdminResourceNotFoundException;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.utils.MongoQueryHelper;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class ActivityAdminService {

    private final MongoTemplate activityTransportMongoTemplate;
    private final AuditLogService auditLogService;

    public ActivityAdminService(
            @Qualifier("activityTransportMongoTemplate") MongoTemplate activityTransportMongoTemplate,
            AuditLogService auditLogService) {
        this.activityTransportMongoTemplate = activityTransportMongoTemplate;
        this.auditLogService = auditLogService;
    }

    private String collectionName() {
        return MongoQueryHelper.resolveCollection(activityTransportMongoTemplate, "activities", "activity");
    }

    public PagedResult<Map<String, Object>> listActivities(int page, int size) {
        return MongoQueryHelper.findPage(activityTransportMongoTemplate, collectionName(), new Query(), page, size, false);
    }

    public Map<String, Object> getActivity(String activityId) {
        Document doc = MongoQueryHelper.findById(activityTransportMongoTemplate, collectionName(), activityId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Activity not found: " + activityId));
        return MongoQueryHelper.toMap(doc, false);
    }

    public Map<String, Object> createActivity(Map<String, Object> payload) {
        Document doc = new Document(payload);
        doc.remove("_id");
        doc.remove("id");
        doc.putIfAbsent("createdAt", Instant.now());
        doc.put("updatedAt", Instant.now());

        Document saved = activityTransportMongoTemplate.insert(doc, collectionName());
        Map<String, Object> mapped = MongoQueryHelper.toMap(saved, false);
        auditLogService.record(AuditAction.CREATE, "ACTIVITY", String.valueOf(mapped.get("id")),
                String.valueOf(doc.getOrDefault("name", doc.getOrDefault("title", "Activity"))));
        return mapped;
    }

    public Map<String, Object> updateActivity(String activityId, Map<String, Object> payload) {
        String col = collectionName();
        MongoQueryHelper.findById(activityTransportMongoTemplate, col, activityId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Activity not found: " + activityId));

        Update update = new Update().set("updatedAt", Instant.now());
        payload.forEach((k, v) -> {
            if (!"_id".equals(k) && !"id".equals(k)) {
                update.set(k, v);
            }
        });

        activityTransportMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(activityId)), update, col);
        auditLogService.record(AuditAction.UPDATE, "ACTIVITY", activityId, "Activity updated");
        return getActivity(activityId);
    }

    public void deleteActivity(String activityId) {
        String col = collectionName();
        MongoQueryHelper.findById(activityTransportMongoTemplate, col, activityId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Activity not found: " + activityId));

        activityTransportMongoTemplate.remove(new Query(MongoQueryHelper.idCriteria(activityId)), col);
        auditLogService.record(AuditAction.DELETE, "ACTIVITY", activityId, "Activity deleted");
    }
}
