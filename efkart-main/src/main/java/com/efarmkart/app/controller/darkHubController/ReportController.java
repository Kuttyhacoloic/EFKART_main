package com.efarmkart.app.controller.darkHubController;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.darkHubService.*;
import com.efarmkart.app.model.darkHubModel.*;

import lombok.Data;
import lombok.RequiredArgsConstructor;


@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/reports")
class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Report>>> getAllReports() {
        List<Report> response = reportService.getAll();
        if (response == null || response.isEmpty()) {
            throw new ResourceNotFoundException("No reports found");
        }
        return ResponseEntity.ok(new ApiResponse<>("Reports found", response, true));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Optional<Report>>> getReportById(@PathVariable Long id) {
        Optional<Report> res = reportService.findById(id);
        if (res.isEmpty()) {
            throw new ResourceNotFoundException("Report not found for ID: " + id);
        }
        return ResponseEntity.ok(new ApiResponse<>("Report found", res, true));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Report>> createReport(@RequestBody Report report) {
        Report res = reportService.createReport(report);
        return ResponseEntity.ok(new ApiResponse<>("Report created", res, true));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteReport(@PathVariable Long id) {
        String result = reportService.delete(id);
        if (result == null) {
            throw new ResourceNotFoundException("Report not found for deletion");
        }
        return ResponseEntity.ok(new ApiResponse<>("Report deleted", result, true));
    }
}