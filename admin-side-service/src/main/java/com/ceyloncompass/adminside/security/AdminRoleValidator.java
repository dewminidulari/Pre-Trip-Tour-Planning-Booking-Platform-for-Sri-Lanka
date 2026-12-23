package com.ceyloncompass.adminside.security;

import com.ceyloncompass.adminside.enums.EmployeeType;
import com.ceyloncompass.adminside.Exception.UnauthorizedAdminException;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class AdminRoleValidator {

    public void requireModuleAccess(EmployeeType currentType, String module) {
        if (currentType == null || !currentType.canAccess(module)) {
            throw new UnauthorizedAdminException(
                    "Employee type " + currentType + " is not allowed to access module: " + module
            );
        }
    }

    public void requireAnyEmployeeType(EmployeeType currentType, Set<EmployeeType> allowedTypes) {
        if (currentType == null || (currentType != EmployeeType.SUPER_ADMIN && !allowedTypes.contains(currentType))) {
            throw new UnauthorizedAdminException(
                    "Employee type " + currentType + " is not authorized for this action"
            );
        }
    }
}
