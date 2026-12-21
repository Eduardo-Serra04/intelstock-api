package com.store.api;

import com.store.api.dto.ReportResponse;
import com.store.api.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // GET /api/reports?from=2026-12-01&top=5
    @GetMapping
    public ReportResponse getReport(
            @RequestParam(required = false) String from,
            @RequestParam(defaultValue = "5") int top) {
        return reportService.getFullReport(from, top);
    }
}
