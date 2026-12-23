package com.ceyloncompass.adminside.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document(collection = "admin_settings")
public class AdminSettings {
    @Id
    private String id;
    private String key;
    private BigDecimal platformCommissionPercent;
    private boolean maintenanceMode;
    private Instant updatedAt;
}
