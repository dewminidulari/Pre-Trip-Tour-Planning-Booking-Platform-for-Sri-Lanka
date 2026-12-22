package com.ceyloncompass.adminside.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;

@Configuration
@EnableMongoAuditing
public class MongoConfig {

    @Value("${mongo.base-uri}")
    private String baseUri;

    @Bean
    public MongoClient mongoClient() {
        return MongoClients.create(baseUri);
    }

    @Primary
    @Bean(name = "mongoTemplate")
    public MongoTemplate adminMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.admin:admin_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }

    @Bean(name = "userMongoTemplate")
    public MongoTemplate userMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.user:user_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }

    @Bean(name = "bookingMongoTemplate")
    public MongoTemplate bookingMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.booking:booking_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }

    @Bean(name = "destinationMongoTemplate")
    public MongoTemplate destinationMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.destination:destination_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }

    @Bean(name = "hotelMongoTemplate")
    public MongoTemplate hotelMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.hotel:hotel_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }

    @Bean(name = "activityTransportMongoTemplate")
    public MongoTemplate activityTransportMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.activity-transport:activity_transport_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }

    @Bean(name = "tripMongoTemplate")
    public MongoTemplate tripMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.trip:trip_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }

    @Bean(name = "reviewMongoTemplate")
    public MongoTemplate reviewMongoTemplate(
            MongoClient mongoClient,
            @Value("${mongo.db.review:review_db}") String dbName) {
        return new MongoTemplate(new SimpleMongoClientDatabaseFactory(mongoClient, dbName));
    }
}
