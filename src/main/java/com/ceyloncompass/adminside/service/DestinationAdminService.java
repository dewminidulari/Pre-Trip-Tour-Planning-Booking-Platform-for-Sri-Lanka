package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.service.DestinationServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DestinationAdminService {

    private final DestinationServiceClient destinationServiceClient;

    public String listDestinations(int page, int size) {
        return destinationServiceClient.fetchDestinations(page, size);
    }
}
