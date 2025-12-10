package com.renttrack.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyDTO {
    private String id;
    private String title;
    private String address;
    private Integer bhk;
    private Double price;
    private List<String> images;
    private List<String> tags;
    private Boolean available;
    private Long createdAt;
}