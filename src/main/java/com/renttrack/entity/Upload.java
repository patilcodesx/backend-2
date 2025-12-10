package com.renttrack.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "uploads")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Upload {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String filename;

    private String fileType;
    private Long fileSize;
    private String filePath;
    private String status;
    private String parsedJson;

    @Column(name = "uploaded_at", nullable = false, updatable = false)
    private Long uploadedAt;

    @Column(name = "uploaded_by_id")
    private String uploadedById;


    @Column(name = "processed_at")
    private Long processedAt;



    @PrePersist
    public void prePersist() {
        this.uploadedAt = System.currentTimeMillis();
    }
}