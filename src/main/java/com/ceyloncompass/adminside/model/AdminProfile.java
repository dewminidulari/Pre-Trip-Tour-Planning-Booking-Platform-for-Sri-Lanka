package com.ceyloncompass.adminside.model;

import com.ceyloncompass.adminside.enums.EmployeeType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "admin_profiles")
public class AdminProfile {
    @Id
    private String id;

    @Indexed(unique = true)
    private String email;

    private String fullName;

    @JsonIgnore
    private String passwordHash;

    private EmployeeType employeeType;
    private boolean active = true;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
