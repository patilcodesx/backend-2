package com.renttrack.controller;

import com.renttrack.dto.PaymentDTO;
import com.renttrack.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping
    public ResponseEntity<List<PaymentDTO>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentDTO> getPaymentById(@PathVariable String id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<PaymentDTO>> getTenantLedger(@PathVariable String tenantId) {
        return ResponseEntity.ok(paymentService.getTenantLedger(tenantId));
    }

    @PutMapping("/{id}/mark-paid")
    public ResponseEntity<PaymentDTO> markPaymentPaid(@PathVariable String id, @RequestBody PaymentDTO dto, Authentication auth) {
        return ResponseEntity.ok(paymentService.markPaymentPaid(id, dto, auth.getName()));
    }

    @PostMapping("/record-manual")
    public ResponseEntity<PaymentDTO> recordManualPayment(@RequestBody PaymentDTO dto, Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.recordManualPayment(dto, auth.getName()));
    }

    @GetMapping("/overdue/list")
    public ResponseEntity<List<PaymentDTO>> getOverduePayments() {
        return ResponseEntity.ok(paymentService.getOverduePayments());
    }
}