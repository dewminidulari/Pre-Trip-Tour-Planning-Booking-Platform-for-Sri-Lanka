package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.PaymentAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/payments")
@RequiredArgsConstructor
public class PaymentAdminController {

    private final PaymentAdminService paymentAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listPayments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String status) {
        authService.verifyModule("PAYMENTS");
        return ApiResponse.ok("Payments fetched", paymentAdminService.listPayments(page, size, status));
    }

    @GetMapping("/refunds")
    public ApiResponse<PagedResult<Map<String, Object>>> listRefunds(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("PAYMENTS");
        return ApiResponse.ok("Refunds fetched", paymentAdminService.listRefunds(page, size));
    }

    @GetMapping("/{paymentId}")
    public ApiResponse<Map<String, Object>> getPayment(@PathVariable String paymentId) {
        authService.verifyModule("PAYMENTS");
        return ApiResponse.ok("Payment fetched", paymentAdminService.getPayment(paymentId));
    }

    @PostMapping("/{paymentId}/refund")
    public ApiResponse<Map<String, Object>> refund(
            @PathVariable String paymentId,
            @RequestParam(required = false) String reason) {
        authService.verifyModule("PAYMENTS");
        return ApiResponse.ok("Refund processed", paymentAdminService.refund(paymentId, reason));
    }
}
