package com.renttrack.service;

import com.renttrack.dto.PaymentDTO;
import com.renttrack.entity.Payment;
import com.renttrack.entity.Tenant;
import com.renttrack.repository.PaymentRepository;
import com.renttrack.repository.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private TenantRepository tenantRepository;

    @Autowired
    private ActivityService activityService;

    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PaymentDTO> getTenantLedger(String tenantId) {
        return paymentRepository.findByTenantIdOrderByCreatedAtDesc(tenantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PaymentDTO getPaymentById(String id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return convertToDTO(payment);
    }

    public PaymentDTO markPaymentPaid(String id, PaymentDTO dto, String userId) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("paid");
        payment.setPaidDate(dto.getPaidDate());
        payment.setMethod(dto.getMethod());
        payment.setReceiptUrl(dto.getReceiptUrl());

        Payment saved = paymentRepository.save(payment);
        activityService.logActivity("payment_received",
                "Payment received from " + payment.getTenantName() + " - " + payment.getAmount(),
                id, userId);
        return convertToDTO(saved);
    }

    public PaymentDTO recordManualPayment(PaymentDTO dto, String userId) {
        Tenant tenant = tenantRepository.findById(dto.getTenantId())
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        Payment payment = Payment.builder()
                .tenant(tenant)
                .tenantName(tenant.getName())
                .month(dto.getMonth())
                .dueDate(dto.getDueDate())
                .amount(dto.getAmount())
                .status("paid")
                .paidDate(dto.getPaidDate())
                .method(dto.getMethod())
                .receiptUrl(dto.getReceiptUrl())
                .build();

        Payment saved = paymentRepository.save(payment);
        activityService.logActivity("payment_recorded",
                "Manual payment recorded - " + saved.getAmount(),
                saved.getId(), userId);
        return convertToDTO(saved);
    }

    public List<PaymentDTO> getOverduePayments() {
        return paymentRepository.findByStatus("overdue").stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private PaymentDTO convertToDTO(Payment payment) {
        return PaymentDTO.builder()
                .id(payment.getId())
                .tenantId(payment.getTenant().getId())
                .tenantName(payment.getTenantName())
                .propertyId(payment.getProperty() != null ? payment.getProperty().getId() : null)
                .month(payment.getMonth())
                .dueDate(payment.getDueDate())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .paidDate(payment.getPaidDate())
                .method(payment.getMethod())
                .receiptUrl(payment.getReceiptUrl())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}