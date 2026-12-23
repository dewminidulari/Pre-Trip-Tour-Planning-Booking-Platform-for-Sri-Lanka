package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.Exception.AdminResourceNotFoundException;
import com.ceyloncompass.adminside.dto.CreateAdminRequest;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.enums.EmployeeType;
import com.ceyloncompass.adminside.model.AdminProfile;
import com.ceyloncompass.adminside.repository.AdminProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminManagementService {

    private final AdminProfileRepository adminProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogService auditLogService;

    public List<AdminProfile> listAdmins() {
        return adminProfileRepository.findAll();
    }

    public AdminProfile createAdmin(CreateAdminRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (adminProfileRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalStateException("Admin account already exists with email: " + normalizedEmail);
        }

        AdminProfile profile = new AdminProfile();
        profile.setEmail(normalizedEmail);
        profile.setFullName(request.fullName().trim());
        profile.setPasswordHash(passwordEncoder.encode(request.password()));
        profile.setEmployeeType(request.employeeType());
        profile.setActive(true);

        AdminProfile saved = adminProfileRepository.save(profile);
        auditLogService.record(AuditAction.CREATE, "ADMIN_PROFILE", saved.getId(),
                normalizedEmail + " (" + request.employeeType() + ")");
        return saved;
    }

    public AdminProfile getById(String id) {
        return adminProfileRepository.findById(id)
                .orElseThrow(() -> new AdminResourceNotFoundException("Admin profile not found: " + id));
    }

    public AdminProfile updateRole(String id, EmployeeType employeeType) {
        AdminProfile profile = getById(id);
        EmployeeType previousRole = profile.getEmployeeType();
        profile.setEmployeeType(employeeType);
        AdminProfile updated = adminProfileRepository.save(profile);
        auditLogService.record(AuditAction.UPDATE, "ADMIN_PROFILE", id,
                "Role changed from " + previousRole + " to " + employeeType);
        return updated;
    }

    public AdminProfile updateStatus(String id, boolean active) {
        AdminProfile profile = getById(id);
        profile.setActive(active);
        AdminProfile updated = adminProfileRepository.save(profile);
        auditLogService.record(active ? AuditAction.RESTORE : AuditAction.SUSPEND, "ADMIN_PROFILE", id,
                "active=" + active);
        return updated;
    }

    public void deleteAdmin(String id) {
        AdminProfile profile = getById(id);
        adminProfileRepository.delete(profile);
        auditLogService.record(AuditAction.DELETE, "ADMIN_PROFILE", id, profile.getEmail());
    }
}
