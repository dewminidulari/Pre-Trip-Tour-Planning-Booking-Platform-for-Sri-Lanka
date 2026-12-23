
package com.example.activity_hotel.activity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "activities")
public class activityEntity {

    @Id
    private String id;

    private String activityName;
    private String description;

    private String town;
    private String location;

    private double pricePerPerson;
    private String duration;

    private double rating;

    private String imageUrl;
}
