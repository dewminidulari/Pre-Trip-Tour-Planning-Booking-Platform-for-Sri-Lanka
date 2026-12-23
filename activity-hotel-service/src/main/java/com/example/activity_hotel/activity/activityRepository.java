
package com.example.activity_hotel.activity;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface activityRepository
        extends MongoRepository<activityEntity, String> {

    List<activityEntity> findByTownContainingIgnoreCase(
            String town
    );
}
