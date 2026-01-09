package com.sboot.controller;

import com.sboot.dto.ProductionScheduleReportDTO;
import com.sboot.dto.ProductionScheduleReportFilterDTO;
import com.sboot.service.ProductionScheduleReportService;
import com.sboot.util.ProductionScheduleReportExportUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports/export")
public class ProductionScheduleReportExportController {

    private final ProductionScheduleReportService reportService;

    public ProductionScheduleReportExportController(ProductionScheduleReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping("/production-schedule")
    public ResponseEntity<byte[]> exportProductionScheduleReport(
            @RequestParam(name = "exportType", defaultValue = "pdf") String type,
            @RequestBody(required = false) ProductionScheduleReportFilterDTO filter) throws Exception {

        if (filter == null) {
            filter = new ProductionScheduleReportFilterDTO(); // fallback to empty filter
        }

        List<ProductionScheduleReportDTO> report = reportService.getProductionScheduleReport(filter);

        byte[] data;
        String filename;

        if ("csv".equalsIgnoreCase(type)) {
            data = ProductionScheduleReportExportUtil.exportCsv(report);
            filename = "production_schedule_report.csv";
        } else {
            data = ProductionScheduleReportExportUtil.exportPdf(report);
            filename = "production_schedule_report.pdf";
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType("csv".equalsIgnoreCase(type) ? MediaType.TEXT_PLAIN : MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", filename);

        return ResponseEntity.ok().headers(headers).body(data);
    }
}