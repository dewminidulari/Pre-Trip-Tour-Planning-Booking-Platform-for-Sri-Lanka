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
public class ReviewAdminService {

    private final MongoTemplate reviewMongoTemplate;
    private final AuditLogService auditLogService;

    public ReviewAdminService(
            @Qualifier("reviewMongoTemplate") MongoTemplate reviewMongoTemplate,
            AuditLogService auditLogService) {
        this.reviewMongoTemplate = reviewMongoTemplate;
        this.auditLogService = auditLogService;
    }

    public PagedResult<Map<String, Object>> listReviews(int page, int size) {
        return MongoQueryHelper.findPage(reviewMongoTemplate, "reviews", new Query(), page, size, false);
    }

    public Map<String, Object> moderateReview(String reviewId, boolean approved) {
        MongoQueryHelper.findById(reviewMongoTemplate, "reviews", reviewId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Review not found: " + reviewId));

        Update update = new Update()
                .set("approved", approved)
                .set("status", approved ? "PUBLISHED" : "HIDDEN")
                .set("moderatedAt", Instant.now());

        reviewMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(reviewId)), update, "reviews");
        auditLogService.record(
                approved ? AuditAction.APPROVE : AuditAction.REJECT,
                "REVIEW",
                reviewId,
                "approved=" + approved
        );

        Document updated = MongoQueryHelper.findById(reviewMongoTemplate, "reviews", reviewId).orElseThrow();
        return MongoQueryHelper.toMap(updated, false);
    }

    public void deleteReview(String reviewId) {
        MongoQueryHelper.findById(reviewMongoTemplate, "reviews", reviewId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Review not found: " + reviewId));

        reviewMongoTemplate.remove(new Query(MongoQueryHelper.idCriteria(reviewId)), "reviews");
        auditLogService.record(AuditAction.DELETE, "REVIEW", reviewId, "Review removed by admin");
    }
}
