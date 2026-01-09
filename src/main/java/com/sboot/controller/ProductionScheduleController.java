package com.sboot.controller;
import com.sboot.dto.DeadlineUpdateRequest;

import com.sboot.dto.ProductionDashboardMetrics;


import com.sboot.dto.ProductionDashboardMetrics;

import com.sboot.dto.ProductionScheduleCreateRequest;
import com.sboot.dto.ProductionScheduleDeadlineDTO;
import com.sboot.dto.ProductionScheduleResponse;
import com.sboot.service.ProductionScheduleService;
import com.sboot.service.PurchaseOrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/production")
public class ProductionScheduleController {

    private final ProductionScheduleService scheduleService;
    private final PurchaseOrderService purchaseOrderService;

    @Autowired
    public ProductionScheduleController(ProductionScheduleService scheduleService,
                                        PurchaseOrderService purchaseOrderService) {
        this.scheduleService = scheduleService;
        this.purchaseOrderService = purchaseOrderService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createOrder(@RequestBody ProductionScheduleCreateRequest request) {
        ProductionScheduleResponse response = scheduleService.createProductionOrder(request);
        if (response == null) {
            return ResponseEntity.ok(Map.of(
                    "message", "⚠ All lines are currently busy. Please try again later."
            ));
        }
        return ResponseEntity.ok(response);
    }

    // ✅ NEW: Get all production schedules
    @GetMapping("/schedules")
    public ResponseEntity<List<ProductionScheduleResponse>> getAllSchedules() {
        List<ProductionScheduleResponse> schedules = scheduleService.getAllSchedules();
        return ResponseEntity.ok(schedules);
    }

    @PutMapping("/{scheduleId}/complete")
    public ResponseEntity<String> completeOrder(@PathVariable Long scheduleId,
                                                @RequestBody Map<String, String> body) {
        String performedBy = body.getOrDefault("performedBy", "UNKNOWN");
        scheduleService.completeProductionOrder(scheduleId, performedBy);
        return ResponseEntity.ok("Production order completed and inventory updated.");
    }

    @PutMapping("/{orderId}/update")
    public String updateOrder(@PathVariable Long orderId,
                              @Valid @RequestBody Map<String, Object> request,
                              Principal principal) {
        String username = principal.getName();
        // purchaseOrderService.updateOrderAndItems(orderId, request, username);
        return "Order updated successfully.";
    }

    

    /*DEADLINE............................*/
    @PutMapping("/{scheduleId}/deadline")
    public ResponseEntity<String> setDeadline(@PathVariable Long scheduleId,
                                              @RequestBody DeadlineUpdateRequest request) {
        scheduleService.setDeadline(scheduleId, request.getDeadline());
        return ResponseEntity.ok("Deadline updated successfully.");
    }
 
    @GetMapping("/deadlines")
    public ResponseEntity<List<ProductionScheduleDeadlineDTO>> getAllDeadlines() {
        List<ProductionScheduleDeadlineDTO> deadlines = scheduleService.getAllSchedulesWithDeadlines();
        return ResponseEntity.ok(deadlines);
    }

    
    /*Dashboard data API........................*/

    @GetMapping("/dashboard")
    public ResponseEntity<ProductionDashboardMetrics> getDashboardMetrics() {
        ProductionDashboardMetrics metrics = new ProductionDashboardMetrics();
        metrics.setTotalOrders(scheduleService.getTotalOrders());
        metrics.setTotalUnits(scheduleService.getTotalActiveUnits());
        metrics.setDeadlines(scheduleService.getAllSchedulesWithDeadlines());
        metrics.setRawMaterialStockByProduct(scheduleService.getRawMaterialStockByProduct());

        return ResponseEntity.ok(metrics);
    }
    
    
    

}



