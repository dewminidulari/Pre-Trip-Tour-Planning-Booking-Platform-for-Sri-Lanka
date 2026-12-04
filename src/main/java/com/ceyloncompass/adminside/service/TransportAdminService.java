package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.service.TransportServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransportAdminService {

    private final TransportServiceClient transportServiceClient;

    public String listTransport(int page, int size) {
        return transportServiceClient.fetchTransportInventory(page, size);
    }
}
