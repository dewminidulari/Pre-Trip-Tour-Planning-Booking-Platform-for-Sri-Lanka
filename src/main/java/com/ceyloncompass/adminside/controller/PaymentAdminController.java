package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.PaymentAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/payments")
@RequiredArgsConstructor
public class PaymentAdminController {
    private final PaymentAdminService paymentAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<String> listPayments(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("PAYMENTS");
        return ApiResponse.ok("Payments fetched", paymentAdminService.listPayments(page, size));
    }

    @PostMapping("/{paymentId}/refund")
    public ApiResponse<Void> refund(@PathVariable String paymentId) {
        authService.verifyModule("PAYMENTS");
        paymentAdminService.refund(paymentId);
        return ApiResponse.ok("Refund processed", null);
    }
}


