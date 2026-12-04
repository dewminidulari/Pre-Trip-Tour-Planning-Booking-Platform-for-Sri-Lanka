package com.ceyloncompass.adminside.security;

import com.ceyloncompass.adminside.enums.EmployeeType;
import com.ceyloncompass.adminside.Exception.UnauthorizedAdminException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AdminAuthorizationService {

    private final AdminRoleValidator roleValidator;

    public String currentActor() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return (auth != null && auth.getPrincipal() != null)
                ? auth.getPrincipal().toString()
                : "system@ceyloncompass.lk";
    }

    public EmployeeType currentEmployeeType() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new UnauthorizedAdminException("Unauthenticated admin request");
        }
        return auth.getAuthorities().stream()
                .map(a -> a.getAuthority().replace("ROLE_", ""))
                .map(val -> {
                    try {
                        return EmployeeType.valueOf(val);
                    } catch (IllegalArgumentException ex) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .findFirst()
                .orElseThrow(() -> new UnauthorizedAdminException("Missing or invalid employeeType claim"));
    }

    public void verifyModule(String module) {
        roleValidator.requireModuleAccess(currentEmployeeType(), module);
    }

    public void verifyEmployeeTypes(Set<EmployeeType> allowedTypes) {
        roleValidator.requireAnyEmployeeType(currentEmployeeType(), allowedTypes);
    }
}
