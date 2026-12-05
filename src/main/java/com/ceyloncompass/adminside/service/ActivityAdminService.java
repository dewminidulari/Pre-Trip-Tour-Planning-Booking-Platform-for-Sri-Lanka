package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.client.ActivityServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActivityAdminService {

    private final ActivityServiceClient activityServiceClient;

    public String listActivities(int page, int size) {
        return activityServiceClient.fetchActivities(page, size);
    }
}