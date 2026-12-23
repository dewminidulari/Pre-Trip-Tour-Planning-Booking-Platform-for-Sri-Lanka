
package com.example.activity_hotel.activity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "*")
public class activityController {

    private final activityService activityService;

    public activityController(activityService activityService) {
        this.activityService = activityService;
    }

    // Search activities using town
    @GetMapping("/search")
    public List<activityDto> searchActivities(
            @RequestParam String town) {

        return activityService.searchActivities(town);
    }

    // Get all activities
    @GetMapping
    public List<activityEntity> getAllActivities() {

        return activityService.getAllActivities();
    }

    

    // Get activity by ID
    @GetMapping("/{id}")
    public activityEntity getActivityById(
            @PathVariable String id) {

        return activityService.getActivityById(id);
    }

    
}
