package com.sboot.controller;

import com.sboot.dto.ProductionScheduleTrackingResponse;
import com.sboot.service.ProductionScheduleTrackingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins ="http://localhost:4200")
@RestController
@RequestMapping("/api/production-tracking")
public class ProductionScheduleTrackingController {

    @Autowired
    private ProductionScheduleTrackingService trackingService;

    // View all production schedules
    @GetMapping
    public List<ProductionScheduleTrackingResponse> getAllProductionOrders() {
        return trackingService.getAllProductionOrders();
    }

    // View production schedule by ID
    @GetMapping("/{id}")
    public Optional<ProductionScheduleTrackingResponse> getProductionOrderById(@PathVariable Long id) {
        return trackingService.getProductionOrderById(id);
    }
}
