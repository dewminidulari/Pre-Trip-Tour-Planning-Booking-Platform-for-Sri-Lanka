package com.ceyloncompass.adminside.dto;

import com.ceyloncompass.adminside.enums.EmployeeType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateAdminRequest(
        @NotBlank(message = "Full name is required") String fullName,
        @Email(message = "Valid email is required") @NotBlank(message = "Email is required") String email,
        @NotBlank(message = "Password is required") @Size(min = 6, message = "Password must be at least 6 characters") String password,
        @NotNull(message = "Employee type is required") EmployeeType employeeType
) {}
