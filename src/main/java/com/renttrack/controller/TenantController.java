package com.renttrack.controller;

import com.renttrack.dto.TenantDTO;
import com.renttrack.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tenants")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class TenantController {

    @Autowired
    private TenantService tenantService;

    @GetMapping
    public ResponseEntity<List<TenantDTO>> getAllTenants() {
        return ResponseEntity.ok(tenantService.getAllTenants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenantDTO> getTenantById(@PathVariable String id) {
        return ResponseEntity.ok(tenantService.getTenantById(id));
    }

    @PostMapping
    public ResponseEntity<TenantDTO> createTenant(@RequestBody TenantDTO dto, Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(tenantService.createTenant(dto, auth.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TenantDTO> updateTenant(@PathVariable String id, @RequestBody TenantDTO dto, Authentication auth) {
        return ResponseEntity.ok(tenantService.updateTenant(id, dto, auth.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTenant(@PathVariable String id, Authentication auth) {
        tenantService.deleteTenant(id, auth.getName());
        return ResponseEntity.noContent().build();
    }
}