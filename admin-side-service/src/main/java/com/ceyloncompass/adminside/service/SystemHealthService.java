package com.ceyloncompass.adminside.service;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class SystemHealthService {

    private final MongoTemplate adminMongoTemplate;
    private final MongoTemplate userMongoTemplate;
    private final MongoTemplate bookingMongoTemplate;
    private final MongoTemplate destinationMongoTemplate;
    private final MongoTemplate hotelMongoTemplate;
    private final MongoTemplate activityTransportMongoTemplate;
    private final MongoTemplate tripMongoTemplate;
    private final MongoTemplate reviewMongoTemplate;

    public SystemHealthService(
            @Qualifier("mongoTemplate") MongoTemplate adminMongoTemplate,
            @Qualifier("userMongoTemplate") MongoTemplate userMongoTemplate,
            @Qualifier("bookingMongoTemplate") MongoTemplate bookingMongoTemplate,
            @Qualifier("destinationMongoTemplate") MongoTemplate destinationMongoTemplate,
            @Qualifier("hotelMongoTemplate") MongoTemplate hotelMongoTemplate,
            @Qualifier("activityTransportMongoTemplate") MongoTemplate activityTransportMongoTemplate,
            @Qualifier("tripMongoTemplate") MongoTemplate tripMongoTemplate,
            @Qualifier("reviewMongoTemplate") MongoTemplate reviewMongoTemplate) {
        this.adminMongoTemplate = adminMongoTemplate;
        this.userMongoTemplate = userMongoTemplate;
        this.bookingMongoTemplate = bookingMongoTemplate;
        this.destinationMongoTemplate = destinationMongoTemplate;
        this.hotelMongoTemplate = hotelMongoTemplate;
        this.activityTransportMongoTemplate = activityTransportMongoTemplate;
        this.tripMongoTemplate = tripMongoTemplate;
        this.reviewMongoTemplate = reviewMongoTemplate;
    }

    public Map<String, Boolean> checkAllServices() {
        Map<String, Boolean> status = new LinkedHashMap<>();
        status.put("admin_db", ping(adminMongoTemplate));
        status.put("user_db", ping(userMongoTemplate));
        status.put("booking_db", ping(bookingMongoTemplate));
        status.put("destination_db", ping(destinationMongoTemplate));
        status.put("hotel_db", ping(hotelMongoTemplate));
        status.put("activity_transport_db", ping(activityTransportMongoTemplate));
        status.put("trip_db", ping(tripMongoTemplate));
        status.put("review_db", ping(reviewMongoTemplate));
        return status;
    }

    public int healthyCount() {
        return (int) checkAllServices().values().stream().filter(Boolean::booleanValue).count();
    }

    private boolean ping(MongoTemplate template) {
        try {
            Document result = template.executeCommand(new Document("ping", 1));
            return result != null && Double.valueOf(1.0).equals(result.getDouble("ok"));
        } catch (Exception ex) {
            return false;
        }
    }
}
