
package com.example.activity_hotel.hotel;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "*")
public class hotelController {

    private final hotelService hotelService;

    public hotelController(hotelService hotelService) {
        this.hotelService = hotelService;
    }

    // Search hotels
    @GetMapping("/search")
    public List<hotelDto> searchHotels(

            @RequestParam String town,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate checkIn,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate checkOut

    ) {

        return hotelService.searchHotels(
                town,
                checkIn,
                checkOut
        );
    }

    // Get all hotels
    @GetMapping
    public List<hotelEntity> getAllHotels() {

        return hotelService.getAllHotels();
    }

    // Add hotel
   

    // Get hotel by ID
    @GetMapping("/{id}")
    public hotelEntity getHotelById(
            @PathVariable String id) {

        return hotelService.getHotelById(id);
    }

    
}
