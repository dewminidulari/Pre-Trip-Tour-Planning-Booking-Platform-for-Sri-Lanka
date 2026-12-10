package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.utils.MongoQueryHelper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class SupplierAdminService {

    private final MongoTemplate hotelMongoTemplate;
    private final AuditLogService auditLogService;

    public SupplierAdminService(
            @Qualifier("hotelMongoTemplate") MongoTemplate hotelMongoTemplate,
            AuditLogService auditLogService) {
        this.hotelMongoTemplate = hotelMongoTemplate;
        this.auditLogService = auditLogService;
    }

    public PagedResult<Map<String, Object>> listPendingSuppliers(int page, int size) {
        Query query = new Query(new Criteria().orOperator(
                Criteria.where("approved").is(false),
                Criteria.where("verified").is(false),
                Criteria.where("status").regex("^PENDING$", "i")
        ));
        return MongoQueryHelper.findPage(hotelMongoTemplate, "hotels", query, page, size, false);
    }

    public void verifySupplier(String supplierId, boolean approved) {
        Update update = new Update()
                .set("verified", approved)
                .set("approved", approved)
                .set("status", approved ? "APPROVED" : "REJECTED")
                .set("updatedAt", Instant.now());

        hotelMongoTemplate.updateFirst(new Query(MongoQueryHelper.idCriteria(supplierId)), update, "hotels");

        String details = "supplierId=" + supplierId + ", approved=" + approved;
        auditLogService.record(approved ? AuditAction.APPROVE : AuditAction.REJECT, "SUPPLIER", supplierId, details);
    }
}
