package com.renttrack.controller;

import com.renttrack.dto.SettingsDTO;
import com.renttrack.service.SettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/settings")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class SettingsController {

    @Autowired
    private SettingsService settingsService;

    @GetMapping
    public ResponseEntity<SettingsDTO> getSettings(Authentication auth) {
        return ResponseEntity.ok(settingsService.getSettings(auth.getName()));
    }

    @PutMapping
    public ResponseEntity<SettingsDTO> updateSettings(@RequestBody SettingsDTO dto, Authentication auth) {
        return ResponseEntity.ok(settingsService.updateSettings(auth.getName(), dto));
    }
}