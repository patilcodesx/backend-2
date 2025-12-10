package com.renttrack.service;

import com.renttrack.dto.DashboardStatsDTO;
import com.renttrack.entity.Payment;
import com.renttrack.repository.PaymentRepository;
import com.renttrack.repository.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private TenantRepository tenantRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    public DashboardStatsDTO getDashboardStats() {
        int totalTenants = (int) tenantRepository.count();

        List<Payment> payments = paymentRepository.findAll();
        int overdue = (int) payments.stream()
                .filter(p -> "overdue".equals(p.getStatus()))
                .count();

        String nextDueDate = payments.stream()
                .filter(p -> "due".equals(p.getStatus()))
                .min((a, b) -> a.getDueDate().compareTo(b.getDueDate()))
                .map(Payment::getDueDate)
                .orElse("N/A");

        double totalRevenue = payments.stream()
                .filter(p -> "paid".equals(p.getStatus()))
                .mapToDouble(p -> p.getAmount() != null ? p.getAmount() : 0)
                .sum();

        return DashboardStatsDTO.builder()
                .totalTenants(totalTenants)
                .overdue(overdue)
                .nextDueDate(nextDueDate)
                .totalRevenue(totalRevenue)
                .build();
    }
}