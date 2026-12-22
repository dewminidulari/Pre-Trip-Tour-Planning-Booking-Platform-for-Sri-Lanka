package com.ceyloncompass.adminside.dto.auth;

import com.ceyloncompass.adminside.enums.EmployeeType;

import java.util.Set;

public record AdminAuthResponse(
        String token,
        String id,
        String email,
        String fullName,
        EmployeeType employeeType,
        Set<String> allowedModules
) {}
