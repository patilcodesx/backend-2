package com.renttrack.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityDTO {
    private String id;
    private String type;
    private String description;
    private String entityId;
    private Long createdAt;
}