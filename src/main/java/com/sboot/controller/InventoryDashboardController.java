package com.sboot.controller;

import com.sboot.service.InventoryDashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/inventory/dashboard")
@CrossOrigin(origins = "*")
public class InventoryDashboardController {

    private final InventoryDashboardService service;

    public InventoryDashboardController(InventoryDashboardService service) {
        this.service = service;
    }

    @GetMapping("/stats")
    public Map<String, Long> getInventoryStats() {
        return service.getInventoryStats();
    }
}
