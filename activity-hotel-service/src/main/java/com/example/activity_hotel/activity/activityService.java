
package com.example.activity_hotel.activity;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class activityService {

    private final activityRepository activityRepository;

    public activityService(activityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    // Search activities by town
    public List<activityDto> searchActivities(String town) {

        List<activityEntity> activities =
                activityRepository.findByTownContainingIgnoreCase(town);

        return activities.stream()
                .map(activity -> new activityDto(
                        activity.getId(),
                        activity.getActivityName(),
                        activity.getDescription(),
                        activity.getTown(),
                        activity.getLocation(),
                        activity.getPricePerPerson(),
                        activity.getDuration(),
                        activity.getRating(),
                        activity.getImageUrl()
                ))
                .toList();
    }

    // Get all activities
    public List<activityEntity> getAllActivities() {

        return activityRepository.findAll();
    }

    

    // Get activity by ID
    public activityEntity getActivityById(String id) {

        return activityRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Activity not found"));
    }

    
}
