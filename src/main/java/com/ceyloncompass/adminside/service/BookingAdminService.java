package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.service.BookingServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingAdminService {

    private final BookingServiceClient bookingServiceClient;

    public String listBookings(int page, int size) {
        return bookingServiceClient.fetchBookings(page, size);
    }
}
