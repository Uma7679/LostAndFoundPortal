package com.umakant.lostandfoundportalapi.controller;


import com.umakant.lostandfoundportalapi.dto.ReporterDTO;
import com.umakant.lostandfoundportalapi.services.ReporterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/public")
public class ReporterController {
    private final ReporterService reporterService;

    public ReporterController(ReporterService reporterService) {
        this.reporterService = reporterService;
    }

    @PostMapping("/register")
    public ResponseEntity<ReporterDTO.ReporterResponse> register(@RequestBody ReporterDTO.NewReporter request) {
        return ResponseEntity.ok(reporterService.register(request));
    }

    @GetMapping
    public ResponseEntity<List<ReporterDTO.ReporterResponse>> getAllReporters() {
        return ResponseEntity.ok(reporterService.getAllReporters());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReporterDTO.ReporterResponse> getReporterById(@PathVariable UUID id) {
        return ResponseEntity.ok(reporterService.getReporterById(id));
    }
}
