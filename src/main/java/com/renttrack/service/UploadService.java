// ...existing code...
package com.renttrack.service;

import com.renttrack.dto.UploadDTO;
import com.renttrack.entity.Upload;
import com.renttrack.repository.UploadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UploadService {

    @Autowired
    private UploadRepository uploadRepository;

    public List<UploadDTO> getAllUploads() {
        return uploadRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UploadDTO getUploadById(String id) {
        Upload upload = uploadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Upload not found"));
        return convertToDTO(upload);
    }

    public UploadDTO createUpload(String filename, String fileType, Long fileSize, String filePath) {
        Upload upload = Upload.builder()
                .filename(filename)
                .fileType(fileType)
                .fileSize(fileSize)
                .filePath(filePath)
                .status("PENDING")
                .build();

        Upload saved = uploadRepository.save(upload);
        return convertToDTO(saved);
    }

    // Controller-compatible methods added:
    public UploadDTO saveUpload(MultipartFile file, String userId) {
        Upload upload = Upload.builder()
                .filename(file.getOriginalFilename())
                .fileType(file.getContentType())
                .fileSize(file.getSize())
                .filePath(null)
                .status("PENDING")
                .build();
        Upload saved = uploadRepository.save(upload);
        return convertToDTO(saved);
    }

    public String getUploadParsed(String id) {
        return uploadRepository.findById(id).map(Upload::getParsedJson).orElse(null);
    }

    public List<UploadDTO> getUserUploads(String userId) {
        // If uploads had user reference, filter by it. For now return all uploads (compile-safe).
        return getAllUploads();
    }

    public UploadDTO processUpload(String id, String parsedJson) {
        Upload upload = uploadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Upload not found"));

        upload.setParsedJson(parsedJson);
        upload.setStatus("PROCESSED");
        upload.setProcessedAt(System.currentTimeMillis());

        uploadRepository.save(upload);
        return convertToDTO(upload);
    }

    public void deleteUpload(String id) {
        uploadRepository.deleteById(id);
    }

    private UploadDTO convertToDTO(Upload upload) {
        return UploadDTO.builder()
                .id(upload.getId())
                .filename(upload.getFilename())
                .fileType(upload.getFileType())
                .fileSize(upload.getFileSize())
                .status(upload.getStatus())
                .uploadedAt(upload.getUploadedAt())
                .processedAt(upload.getProcessedAt())
                .build();
    }
}