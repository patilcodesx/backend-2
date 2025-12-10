package com.renttrack.controller;

import com.renttrack.dto.UploadDTO;
import com.renttrack.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/uploads")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class UploadController {

    @Autowired
    private UploadService uploadService;

    @PostMapping
    public ResponseEntity<UploadDTO> uploadFile(@RequestParam("file") MultipartFile file, Authentication auth) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(uploadService.saveUpload(file, auth.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UploadDTO> getUpload(@PathVariable String id) {
        return ResponseEntity.ok(uploadService.getUploadById(id));
    }

    @GetMapping("/{id}/parsed")
    public ResponseEntity<Object> getUploadParsed(@PathVariable String id) {
        return ResponseEntity.ok(uploadService.getUploadParsed(id));
    }

    @GetMapping("/user/all")
    public ResponseEntity<List<UploadDTO>> getUserUploads(Authentication auth) {
        return ResponseEntity.ok(uploadService.getUserUploads(auth.getName()));
    }
}