package com.renttrack.controller;

import com.renttrack.dto.PropertyDTO;
import com.renttrack.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/properties")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    @GetMapping
    public ResponseEntity<List<PropertyDTO>> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyDTO> getPropertyById(@PathVariable String id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @PostMapping
    public ResponseEntity<PropertyDTO> createProperty(@RequestBody PropertyDTO dto, Authentication auth) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(propertyService.createProperty(dto, auth.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertyDTO> updateProperty(@PathVariable String id, @RequestBody PropertyDTO dto, Authentication auth) {
        return ResponseEntity.ok(propertyService.updateProperty(id, dto, auth.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable String id, Authentication auth) {
        propertyService.deleteProperty(id, auth.getName());
        return ResponseEntity.noContent().build();
    }
}