package com.sboot.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sboot.entity.PurchaseOrder;
import com.sboot.repository.PurchaseOrderRepository;
import com.sboot.service.PurchaseViewOrderService;

@CrossOrigin(origins ="http://localhost:4200")
@RestController
@RequestMapping("/api/procurement/orders")
public class TrackOrderController {

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @GetMapping("/{id}")
    public ResponseEntity<?> trackOrderById(@PathVariable Long id) {
        Optional<PurchaseOrder> optionalOrder = purchaseOrderRepository.findById(id);

        if (optionalOrder.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        PurchaseOrder order = optionalOrder.get();

        String response = "Order ID: " + order.getPoId() + 
                          ", Delivery Status: " + order.getPoDeliveryStatus();

        return ResponseEntity.ok(response);
    }
}
