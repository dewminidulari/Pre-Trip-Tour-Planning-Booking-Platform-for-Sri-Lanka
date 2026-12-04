package com.ceyloncompass.adminside.service;

import com.ceyloncompass.adminside.dto.CreateAdminRequest;
import com.ceyloncompass.adminside.enums.AuditAction;
import com.ceyloncompass.adminside.Exception.AdminResourceNotFoundException;
import com.ceyloncompass.adminside.model.AdminProfile;
import com.ceyloncompass.adminside.repository.AdminProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminManagementService {

    private final AdminProfileRepository adminProfileRepository;
    private final AuditLogService auditLogService;

    public List<AdminProfile> listAdmins() {
        return adminProfileRepository.findAll();
    }

    public AdminProfile createAdmin(CreateAdminRequest request) {
        AdminProfile profile = new AdminProfile();
        profile.setEmail(request.email());
        profile.setFullName(request.fullName());
        profile.setEmployeeType(request.employeeType());
        profile.setActive(true);
        AdminProfile saved = adminProfileRepository.save(profile);
        auditLogService.record(AuditAction.CREATE, "ADMIN_PROFILE", saved.getId(), request.email());
        return saved;
    }

    public AdminProfile getById(String id) {
        return adminProfileRepository.findById(id)
                .orElseThrow(() -> new AdminResourceNotFoundException("Admin profile not found: " + id));
    }
}
