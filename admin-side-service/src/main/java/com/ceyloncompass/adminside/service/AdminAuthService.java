package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.UnauthorizedAdminException;
import com.ceyloncompass.adminside.dto.CreateAdminRequest;
import com.ceyloncompass.adminside.dto.auth.AdminAuthResponse;
import com.ceyloncompass.adminside.dto.auth.AdminLoginRequest;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.enums.EmployeeType;
import com.ceyloncompass.adminside.model.AdminProfile;
import com.ceyloncompass.adminside.repository.AdminProfileRepository;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminAuthService {

    private final AdminProfileRepository adminProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuditLogService auditLogService;
    private final AdminAuthorizationService authService;

    public AdminAuthResponse bootstrapSuperAdmin(CreateAdminRequest request) {
        if (adminProfileRepository.existsByEmployeeType(EmployeeType.SUPER_ADMIN)) {
            throw new IllegalStateException("A SUPER_ADMIN account already exists. Please sign in instead.");
        }
        String normalizedEmail = request.email().trim().toLowerCase();
        if (adminProfileRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalStateException("Email is already registered: " + normalizedEmail);
        }

        AdminProfile admin = new AdminProfile();
        admin.setFullName(request.fullName().trim());
        admin.setEmail(normalizedEmail);
        admin.setPasswordHash(passwordEncoder.encode(request.password()));
        admin.setEmployeeType(EmployeeType.SUPER_ADMIN);
        admin.setActive(true);

        AdminProfile saved = adminProfileRepository.save(admin);
        String token = jwtTokenProvider.generateToken(saved);
        return toAuthResponse(saved, token);
    }

    public AdminAuthResponse login(AdminLoginRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        AdminProfile admin = adminProfileRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new UnauthorizedAdminException("Invalid email or password"));

        if (!admin.isActive()) {
            throw new UnauthorizedAdminException("Admin account is deactivated");
        }
        if (admin.getPasswordHash() == null || !passwordEncoder.matches(request.password(), admin.getPasswordHash())) {
            throw new UnauthorizedAdminException("Invalid email or password");
        }

        String token = jwtTokenProvider.generateToken(admin);
        auditLogService.recordForActor(admin.getEmail(), AuditAction.LOGIN, "ADMIN_PROFILE", admin.getId(),
                "Admin logged in as " + admin.getEmployeeType());
        return toAuthResponse(admin, token);
    }

    public AdminAuthResponse currentProfile() {
        String email = authService.currentActor();
        EmployeeType type = authService.currentEmployeeType();
        AdminProfile profile = adminProfileRepository.findByEmail(email)
                .orElse(null);

        if (profile != null) {
            return toAuthResponse(profile, null);
        }
        return new AdminAuthResponse(null, null, email, email, type, type.getAllowedModules());
    }

    private AdminAuthResponse toAuthResponse(AdminProfile admin, String token) {
        return new AdminAuthResponse(
                token,
                admin.getId(),
                admin.getEmail(),
                admin.getFullName(),
                admin.getEmployeeType(),
                admin.getEmployeeType().getAllowedModules()
        );
    }
}
