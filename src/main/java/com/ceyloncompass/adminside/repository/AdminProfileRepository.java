package com.ceyloncompass.adminside.repository;

import com.ceyloncompass.adminside.enums.EmployeeType;
import com.ceyloncompass.adminside.model.AdminProfile;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface AdminProfileRepository extends MongoRepository<AdminProfile, String> {
    Optional<AdminProfile> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByEmployeeType(EmployeeType employeeType);
}
