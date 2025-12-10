package com.renttrack.repository;

import com.renttrack.entity.Upload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UploadRepository extends JpaRepository<Upload, String> {
    List<Upload> findByUploadedByIdOrderByUploadedAtDesc(String userId);
    List<Upload> findByStatus(String status);
}