package com.ceyloncompass.adminside.repository;

import com.ceyloncompass.adminside.model.AdminSettings;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface AdminSettingsRepository extends MongoRepository<AdminSettings, String> {
    Optional<AdminSettings> findByKey(String key);
}
