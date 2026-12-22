package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.AdminResourceNotFoundException;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.utils.MongoQueryHelper;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class PaymentAdminService {

    private final MongoTemplate bookingMongoTemplate;
    private final AuditLogService auditLogService;
    private final AdminAuthorizationService authService;

    public PaymentAdminService(
            @Qualifier("bookingMongoTemplate") MongoTemplate bookingMongoTemplate,
            AuditLogService auditLogService,
            AdminAuthorizationService authService) {
        this.bookingMongoTemplate = bookingMongoTemplate;
        this.auditLogService = auditLogService;
        this.authService = authService;
    }

    public PagedResult<Map<String, Object>> listPayments(int page, int size, String status) {
        Query query = new Query();
        if (status != null && !status.isBlank()) {
            query.addCriteria(Criteria.where("status").regex("^" + status.trim() + "$", "i"));
        }
        return MongoQueryHelper.findPage(bookingMongoTemplate, "payments", query, page, size, false);
    }

    public Map<String, Object> getPayment(String paymentId) {
        Document doc = MongoQueryHelper.findById(bookingMongoTemplate, "payments", paymentId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Payment not found: " + paymentId));
        return MongoQueryHelper.toMap(doc, false);
    }

    public PagedResult<Map<String, Object>> listRefunds(int page, int size) {
        return MongoQueryHelper.findPage(bookingMongoTemplate, "refunds", new Query(), page, size, false);
    }

    public Map<String, Object> refund(String paymentId, String reason) {
        Document payment = MongoQueryHelper.findById(bookingMongoTemplate, "payments", paymentId)
                .orElseThrow(() -> new AdminResourceNotFoundException("Payment not found: " + paymentId));

        Update update = new Update()
                .set("status", "REFUNDED")
                .set("refundedAt", Instant.now())
                .set("refundedBy", authService.currentActor());
        bookingMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(paymentId)), update, "payments");

        Object amount = payment.get("amount");
        if (amount == null) {
            amount = payment.get("amountLkr");
        }
        if (amount == null) {
            amount = payment.get("total_amount");
        }

        Document refundDoc = new Document()
                .append("paymentId", paymentId)
                .append("bookingId", payment.getOrDefault("bookingId", payment.get("booking_id")))
                .append("amount", amount)
                .append("reason", (reason != null && !reason.isBlank()) ? reason : "Admin initiated refund")
                .append("status", "PROCESSED")
                .append("processedBy", authService.currentActor())
                .append("createdAt", Instant.now());

        Document savedRefund = bookingMongoTemplate.insert(refundDoc, "refunds");
        auditLogService.record(AuditAction.REFUND, "PAYMENT", paymentId,
                "Refund processed. refundId=" + savedRefund.get("_id"));
        return MongoQueryHelper.toMap(savedRefund, false);
    }
}
