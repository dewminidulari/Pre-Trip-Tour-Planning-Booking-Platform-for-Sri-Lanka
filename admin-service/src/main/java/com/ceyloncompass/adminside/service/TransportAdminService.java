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
public class TransportAdminService {

    private final MongoTemplate activityTransportMongoTemplate;
    private final AuditLogService auditLogService;

    public TransportAdminService(
            @Qualifier("activityTransportMongoTemplate") MongoTemplate activityTransportMongoTemplate,
            AuditLogService auditLogService) {
        this.activityTransportMongoTemplate = activityTransportMongoTemplate;
        this.auditLogService = auditLogService;
    }

    private String collectionName() {
        return MongoQueryHelper.resolveCollection(
                activityTransportMongoTemplate, "transports", "transport", "vehicles", "transport_options");
    }

    public PagedResult<Map<String, Object>> listTransport(int page, int size) {
        return MongoQueryHelper.findPage(activityTransportMongoTemplate, collectionName(), new Query(), page, size, false);
    }

    public Map<String, Object> getTransport(String transportId) {
        Document doc = MongoQueryHelper.findById(activityTransportMongoTemplate, collectionName(), transportId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Transport unit not found: " + transportId));
        return MongoQueryHelper.toMap(doc, false);
    }

    public Map<String, Object> createTransport(Map<String, Object> payload) {
        Document doc = new Document(payload);
        doc.remove("_id");
        doc.remove("id");
        doc.putIfAbsent("createdAt", Instant.now());
        doc.put("updatedAt", Instant.now());

        Document saved = activityTransportMongoTemplate.insert(doc, collectionName());
        Map<String, Object> mapped = MongoQueryHelper.toMap(saved, false);
        auditLogService.record(AuditAction.CREATE, "TRANSPORT", String.valueOf(mapped.get("id")),
                String.valueOf(doc.getOrDefault("vehicleType", doc.getOrDefault("name", "Transport"))));
        return mapped;
    }

    public Map<String, Object> updateTransport(String transportId, Map<String, Object> payload) {
        String col = collectionName();
        MongoQueryHelper.findById(activityTransportMongoTemplate, col, transportId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Transport unit not found: " + transportId));

        Update update = new Update().set("updatedAt", Instant.now());
        payload.forEach((k, v) -> {
            if (!"_id".equals(k) && !"id".equals(k)) {
                update.set(k, v);
            }
        });

        activityTransportMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(transportId)), update, col);
        auditLogService.record(AuditAction.UPDATE, "TRANSPORT", transportId, "Transport updated");
        return getTransport(transportId);
    }

    public void deleteTransport(String transportId) {
        String col = collectionName();
        MongoQueryHelper.findById(activityTransportMongoTemplate, col, transportId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Transport unit not found: " + transportId));

        activityTransportMongoTemplate.remove(new Query(MongoQueryHelper.idCriteria(transportId)), col);
        auditLogService.record(AuditAction.DELETE, "TRANSPORT", transportId, "Transport deleted");
    }
}
