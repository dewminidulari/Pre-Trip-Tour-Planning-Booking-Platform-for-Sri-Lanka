package com.ceyloncompass.adminside.repository;

import com.ceyloncompass.adminside.model.AdminNotification;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface AdminNotificationRepository extends MongoRepository<AdminNotification, String> {}
