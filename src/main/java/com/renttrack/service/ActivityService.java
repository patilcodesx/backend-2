package com.renttrack.service;

import com.renttrack.dto.ActivityDTO;
import com.renttrack.entity.Activity;
import com.renttrack.entity.User;
import com.renttrack.repository.ActivityRepository;
import com.renttrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private UserRepository userRepository;

    public List<ActivityDTO> getRecentActivity() {
        return activityRepository.findTop10ByOrderByCreatedAtDesc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ActivityDTO> getUserActivity(String userId) {
        return activityRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void logActivity(String type, String description, String entityId, String userId) {
        User user = null;
        if (userId != null) {
            user = userRepository.findById(userId).orElse(null);
        }

        Activity activity = Activity.builder()
                .type(type)
                .description(description)
                .entityId(entityId)
                .user(user)
                .build();

        activityRepository.save(activity);
    }

    private ActivityDTO convertToDTO(Activity activity) {
        return ActivityDTO.builder()
                .id(activity.getId())
                .type(activity.getType())
                .description(activity.getDescription())
                .entityId(activity.getEntityId())
                .createdAt(activity.getCreatedAt())
                .build();
    }
}