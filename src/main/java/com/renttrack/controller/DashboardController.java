package com.renttrack.controller;

import com.renttrack.dto.DashboardStatsDTO;
import com.renttrack.dto.ActivityDTO;
import com.renttrack.service.DashboardService;
import com.renttrack.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @Autowired
    private ActivityService activityService;

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsDTO> getDashboardStats() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }

    @GetMapping("/activity")
    public ResponseEntity<List<ActivityDTO>> getRecentActivity() {
        return ResponseEntity.ok(activityService.getRecentActivity());
    }

    @GetMapping("/activity/user")
    public ResponseEntity<List<ActivityDTO>> getUserActivity(Authentication auth) {
        return ResponseEntity.ok(activityService.getUserActivity(auth.getName()));
    }
}