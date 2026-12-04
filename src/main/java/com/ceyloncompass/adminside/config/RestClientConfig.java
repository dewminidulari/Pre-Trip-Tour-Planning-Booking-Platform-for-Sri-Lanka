package com.ceyloncompass.adminside.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
public class RestClientConfig {

    private RestClient buildClient(String baseUrl) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(10));
        return RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .build();
    }

    @Bean
    public RestClient bookingRestClient(@Value("${services.booking-url:http://localhost:8082}") String url) {
        return buildClient(url);
    }
    @Bean
    public RestClient authRestClient(@Value("${services.auth-url:http://localhost:8081}") String url) {
        return buildClient(url);
    }

    @Bean
    public RestClient hotelRestClient(@Value("${services.hotel-url:http://localhost:8083}") String url) {
        return buildClient(url);
    }

    @Bean
    public RestClient activityRestClient(@Value("${services.activity-url:http://localhost:8084}") String url) {
        return buildClient(url);
    }

    @Bean
    public RestClient destinationRestClient(@Value("${services.destination-url:http://localhost:8085}") String url) {
        return buildClient(url);
    }

    @Bean
    public RestClient transportRestClient(@Value("${services.transport-url:http://localhost:8086}") String url) {
        return buildClient(url);
    }

    @Bean
    public RestClient tripRestClient(@Value("${services.trip-url:http://localhost:8087}") String url) {
        return buildClient(url);
    }

    @Bean
    public RestClient paymentRestClient(@Value("${services.payment-url:http://localhost:8088}") String url) {
        return buildClient(url);
    }

    @Bean
    public RestClient notificationRestClient(@Value("${services.notification-url:http://localhost:8090}") String url) {
        return buildClient(url);
    }
}
