package com.renttrack.service;

import com.renttrack.dto.PropertyDTO;
import com.renttrack.entity.Property;
import com.renttrack.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private ActivityService activityService;

    public List<PropertyDTO> getAllProperties() {
        return propertyRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PropertyDTO getPropertyById(String id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));
        return convertToDTO(property);
    }

    public PropertyDTO createProperty(PropertyDTO dto, String userId) {
        Property property = Property.builder()
                .title(dto.getTitle())
                .address(dto.getAddress())
                .bhk(dto.getBhk())
                .price(dto.getPrice())
                .images(dto.getImages())
                .tags(dto.getTags())
                .available(true)
                .build();

        Property saved = propertyRepository.save(property);
        activityService.logActivity("property_created", "Property: " + property.getTitle(), saved.getId(), userId);
        return convertToDTO(saved);
    }

    public PropertyDTO updateProperty(String id, PropertyDTO dto, String userId) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        property.setTitle(dto.getTitle());
        property.setAddress(dto.getAddress());
        property.setBhk(dto.getBhk());
        property.setPrice(dto.getPrice());
        property.setImages(dto.getImages());
        property.setTags(dto.getTags());
        property.setAvailable(dto.getAvailable());

        Property saved = propertyRepository.save(property);
        activityService.logActivity("property_updated", "Property: " + property.getTitle(), id, userId);
        return convertToDTO(saved);
    }

    public void deleteProperty(String id, String userId) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found"));
        propertyRepository.deleteById(id);
        activityService.logActivity("property_deleted", "Property: " + property.getTitle(), id, userId);
    }

    private PropertyDTO convertToDTO(Property property) {
        return PropertyDTO.builder()
                .id(property.getId())
                .title(property.getTitle())
                .address(property.getAddress())
                .bhk(property.getBhk())
                .price(property.getPrice())
                .images(property.getImages())
                .tags(property.getTags())
                .available(property.getAvailable())
                .createdAt(property.getCreatedAt())
                .build();
    }
}