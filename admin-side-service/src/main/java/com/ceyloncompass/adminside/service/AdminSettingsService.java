package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.dto.settings.UpdateSettingsRequest;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.model.AdminSettings;
import com.ceyloncompass.adminside.repository.AdminSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AdminSettingsService {

    private static final String DEFAULT_KEY = "platform";

    private final AdminSettingsRepository settingsRepository;
    private final AuditLogService auditLogService;

    public AdminSettings getPlatformSettings() {
        return settingsRepository.findByKey(DEFAULT_KEY).orElseGet(() -> {
            AdminSettings defaults = new AdminSettings();
            defaults.setKey(DEFAULT_KEY);
            defaults.setPlatformCommissionPercent(BigDecimal.valueOf(10));
            defaults.setMaintenanceMode(false);
            defaults.setUpdatedAt(Instant.now());
            return settingsRepository.save(defaults);
        });
    }

    public AdminSettings updatePlatformSettings(UpdateSettingsRequest request) {
        AdminSettings settings = getPlatformSettings();
        settings.setPlatformCommissionPercent(request.platformCommissionPercent());
        settings.setMaintenanceMode(request.maintenanceMode());
        settings.setUpdatedAt(Instant.now());

        AdminSettings saved = settingsRepository.save(settings);
        auditLogService.record(AuditAction.UPDATE, "ADMIN_SETTINGS", saved.getId(),
                "commission=" + request.platformCommissionPercent() + "%, maintenance=" + request.maintenanceMode());
        return saved;
    }
}
