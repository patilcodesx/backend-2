package com.renttrack.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UploadDTO {
    private String id;
    private String filename;
    private String fileType;
    private Long fileSize;
    private String status;
    private Long uploadedAt;
    private Long processedAt;
}