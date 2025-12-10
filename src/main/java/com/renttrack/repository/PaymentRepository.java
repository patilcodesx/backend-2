package com.renttrack.repository;

import com.renttrack.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    List<Payment> findByTenantId(String tenantId);
    List<Payment> findByStatus(String status);
    List<Payment> findByTenantIdOrderByCreatedAtDesc(String tenantId);
}