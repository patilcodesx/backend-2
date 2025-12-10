package com.renttrack.repository;

import com.renttrack.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, String> {
    List<Tenant> findByPropertyId(String propertyId);
    List<Tenant> findByStatus(String status);
}