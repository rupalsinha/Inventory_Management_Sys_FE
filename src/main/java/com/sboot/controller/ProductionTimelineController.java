package com.sboot.controller;
 
import com.sboot.dto.ProductionScheduleDTO;

import com.sboot.service.ProductionTimelineService;

import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
 
import java.time.LocalDate;

import java.util.List;
 
@RestController

@RequestMapping("/api/production-timeline")

public class ProductionTimelineController {
 
    private final ProductionTimelineService service;
 
    public ProductionTimelineController(ProductionTimelineService service) {

        this.service = service;

    }
 
    /**

     * Filter production schedules based on productId, startDate, endDate, quantity, and status.

     * Example:

     * GET /api/production-timeline/filter?productId=1&startDate=2025-09-01&endDate=2025-09-30&status=CREATED

     */

    @GetMapping("/filter")

    public ResponseEntity<List<ProductionScheduleDTO>> filterSchedules(

            @RequestParam(required = false) Long productId,

            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,

            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,

            @RequestParam(required = false) Integer quantity,

            @RequestParam(required = false) String status) {
 
        List<ProductionScheduleDTO> schedules =

                service.filterSchedules(productId, startDate, endDate, quantity, status);
 
        return ResponseEntity.ok(schedules);

    }

}

 