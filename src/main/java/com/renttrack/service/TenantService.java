package com.renttrack.service;

import com.renttrack.dto.TenantDTO;
import com.renttrack.entity.Tenant;
import com.renttrack.entity.Property;
import com.renttrack.repository.TenantRepository;
import com.renttrack.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TenantService {

    @Autowired
    private TenantRepository tenantRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private ActivityService activityService;

    public List<TenantDTO> getAllTenants() {
        return tenantRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TenantDTO getTenantById(String id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));
        return convertToDTO(tenant);
    }

    public TenantDTO createTenant(TenantDTO dto, String userId) {
        Tenant tenant = Tenant.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .govtId(dto.getGovtId())
                .address(dto.getAddress())
                .avatar(dto.getAvatar())
                .propertyName(dto.getPropertyName())
                .rentAmount(dto.getRentAmount())
                .deposit(dto.getDeposit())
                .leaseStart(dto.getLeaseStart())
                .leaseEnd(dto.getLeaseEnd())
                .status("active")
                .build();

        if (dto.getPropertyId() != null && !dto.getPropertyId().isEmpty()) {
            Property property = propertyRepository.findById(dto.getPropertyId())
                    .orElseThrow(() -> new RuntimeException("Property not found"));
            tenant.setProperty(property);
        }

        Tenant saved = tenantRepository.save(tenant);
        activityService.logActivity("tenant_created", "Tenant created: " + tenant.getName(), tenant.getId(), userId);
        return convertToDTO(saved);
    }

    public TenantDTO updateTenant(String id, TenantDTO dto, String userId) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        tenant.setName(dto.getName());
        tenant.setEmail(dto.getEmail());
        tenant.setPhone(dto.getPhone());
        tenant.setGovtId(dto.getGovtId());
        tenant.setAddress(dto.getAddress());
        tenant.setPropertyName(dto.getPropertyName());
        tenant.setRentAmount(dto.getRentAmount());
        tenant.setDeposit(dto.getDeposit());
        tenant.setStatus(dto.getStatus());

        if (dto.getPropertyId() != null && !dto.getPropertyId().isEmpty()) {
            Property property = propertyRepository.findById(dto.getPropertyId())
                    .orElseThrow(() -> new RuntimeException("Property not found"));
            tenant.setProperty(property);
        }

        Tenant saved = tenantRepository.save(tenant);
        activityService.logActivity("tenant_updated", "Tenant updated: " + tenant.getName(), tenant.getId(), userId);
        return convertToDTO(saved);
    }

    public void deleteTenant(String id, String userId) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));
        tenantRepository.deleteById(id);
        activityService.logActivity("tenant_deleted", "Tenant deleted: " + tenant.getName(), id, userId);
    }

    private TenantDTO convertToDTO(Tenant tenant) {
        return TenantDTO.builder()
                .id(tenant.getId())
                .name(tenant.getName())
                .email(tenant.getEmail())
                .phone(tenant.getPhone())
                .govtId(tenant.getGovtId())
                .address(tenant.getAddress())
                .avatar(tenant.getAvatar())
                .propertyId(tenant.getProperty() != null ? tenant.getProperty().getId() : null)
                .propertyName(tenant.getPropertyName())
                .rentAmount(tenant.getRentAmount())
                .deposit(tenant.getDeposit())
                .leaseStart(tenant.getLeaseStart())
                .leaseEnd(tenant.getLeaseEnd())
                .status(tenant.getStatus())
                .createdAt(tenant.getCreatedAt())
                .build();
    }
}