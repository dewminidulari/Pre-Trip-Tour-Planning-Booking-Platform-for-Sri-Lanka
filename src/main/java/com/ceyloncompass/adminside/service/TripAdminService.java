package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.service.TripServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TripAdminService {

    private final TripServiceClient tripServiceClient;

    public String listTrips(int page, int size) {
        return tripServiceClient.fetchTrips(page, size);
    }
}
