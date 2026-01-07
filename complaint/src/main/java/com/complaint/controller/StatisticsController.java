package com.complaint.controller;

import com.complaint.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/overview")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR')")
    public ResponseEntity<Map<String, Object>> getOverview() {
        return ResponseEntity.ok(statisticsService.getOverviewStats());
    }

    @GetMapping("/by-status")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR')")
    public ResponseEntity<Map<String, Long>> getStatsByStatus() {
        return ResponseEntity.ok(statisticsService.getStatsByStatus());
    }

    @GetMapping("/by-category")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR')")
    public ResponseEntity<Map<String, Long>> getStatsByCategory() {
        return ResponseEntity.ok(statisticsService.getStatsByCategory());
    }

    @GetMapping("/by-agent")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR')")
    public ResponseEntity<Map<String, Object>> getStatsByAgent() {
        return ResponseEntity.ok(statisticsService.getStatsByAgent());
    }

    @GetMapping("/resolution-time")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISEUR')")
    public ResponseEntity<Map<String, Object>> getResolutionTime() {
        return ResponseEntity.ok(statisticsService.getResolutionTimeStats());
    }
}
