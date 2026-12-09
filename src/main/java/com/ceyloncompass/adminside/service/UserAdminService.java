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
public class UserAdminService {

    private final MongoTemplate userMongoTemplate;
    private final AuditLogService auditLogService;

    public UserAdminService(
            @Qualifier("userMongoTemplate") MongoTemplate userMongoTemplate,
            AuditLogService auditLogService) {
        this.userMongoTemplate = userMongoTemplate;
        this.auditLogService = auditLogService;
    }

    public PagedResult<Map<String, Object>> listUsers(int page, int size, String search) {
        Query query = new Query();
        if (search != null && !search.isBlank()) {
            String escaped = Pattern.quote(search.trim());
            query.addCriteria(new Criteria().orOperator(
                    Criteria.where("email").regex(escaped, "i"),
                    Criteria.where("fullName").regex(escaped, "i"),
                    Criteria.where("name").regex(escaped, "i"),
                    Criteria.where("username").regex(escaped, "i")
            ));
        }
        return MongoQueryHelper.findPage(userMongoTemplate, "users", query, page, size, true);
    }

    public Map<String, Object> getUserById(String userId) {
        Document userDoc = MongoQueryHelper.findById(userMongoTemplate, "users", userId)
                .orElseThrow(() -> new AdminResourceNotFoundException("User not found: " + userId));

        Map<String, Object> result = new LinkedHashMap<>(MongoQueryHelper.toMap(userDoc, true));

        Query roleQuery = new Query(new Criteria().orOperator(
                Criteria.where("userId").is(userId),
                Criteria.where("user_id").is(userId)
        ));
        List<Map<String, Object>> roleMappings = userMongoTemplate.find(roleQuery, Document.class, "user_roles")
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
        result.put("userRoles", roleMappings);
        return result;
    }

    public Map<String, Object> updateSuspension(String userId, boolean suspended) {
        MongoQueryHelper.findById(userMongoTemplate, "users", userId)
                .orElseThrow(() -> new AdminResourceNotFoundException("User not found: " + userId));

        Update update = new Update()
                .set("suspended", suspended)
                .set("status", suspended ? "SUSPENDED" : "ACTIVE")
                .set("updatedAt", Instant.now());

        userMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(userId)), update, "users");
        auditLogService.record(
                suspended ? AuditAction.SUSPEND : AuditAction.RESTORE,
                "USER",
                userId,
                "suspended=" + suspended
        );
        return getUserById(userId);
    }

    public List<Map<String, Object>> listRoles() {
        return userMongoTemplate.findAll(Document.class, "roles")
                .stream()
                .map(doc -> MongoQueryHelper.toMap(doc, false))
                .toList();
    }
}
