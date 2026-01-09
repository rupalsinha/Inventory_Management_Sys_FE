package com.sboot.controller;
 
 
import com.sboot.entity.LowStockAlert;
import com.sboot.service.LowStockAlertService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/low-stock-alerts")
@CrossOrigin(origins = "*")
public class LowStockAlertController {
 //my task0
    private final LowStockAlertService alertService;
 
    public LowStockAlertController(LowStockAlertService alertService) {
        this.alertService = alertService;
    }
 
    @GetMapping
    public ResponseEntity<List<LowStockAlert>> getAllAlerts() {
        return ResponseEntity.ok(alertService.getAllAlerts());
    }
 
    @PostMapping("/acknowledge/{id}")
    public ResponseEntity<LowStockAlert> acknowledge(@PathVariable Long id) {
        return ResponseEntity.ok(alertService.acknowledgeAlert(id));
    }
 
    @PostMapping("/check")
    public ResponseEntity<String> checkAlerts() {
        alertService.checkAndGenerateAlerts();
        return ResponseEntity.ok("Checked and generated alerts if any");
    }
}