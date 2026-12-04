package com.ceyloncompass.adminside.service;


import com.ceyloncompass.adminside.service.PaymentServiceClient;
import com.ceyloncompass.adminside.enums.AuditAction;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentAdminService {

    private final PaymentServiceClient paymentServiceClient;
    private final AuditLogService auditLogService;

    public String listPayments(int page, int size) {
        return paymentServiceClient.fetchPayments(page, size);
    }

    public void refund(String paymentId) {
        paymentServiceClient.refundPayment(paymentId);
        auditLogService.record(AuditAction.UPDATE, "PAYMENT", paymentId, "Refund initiated for paymentId=" + paymentId);
    }
}
