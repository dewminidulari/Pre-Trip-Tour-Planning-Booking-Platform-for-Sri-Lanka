package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.SupplierAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/suppliers")
@RequiredArgsConstructor
public class SupplierAdminController {
    private final SupplierAdminService supplierAdminService;
    private final AdminAuthorizationService authService;

    @PatchMapping("/{supplierId}/verification")
    public ApiResponse<Void> verify(@PathVariable String supplierId, @RequestParam boolean approved) {
        authService.verifyModule("SUPPLIERS");
        supplierAdminService.verifySupplier(supplierId, approved);
        return ApiResponse.ok("Supplier verification updated", null);
    }
}
