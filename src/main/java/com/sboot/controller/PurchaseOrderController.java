package com.sboot.controller;

import com.sboot.dto.OrderRequest;
import com.sboot.dto.PurchaseOrderCreateRequest;
import com.sboot.dto.PurchaseOrderCreateResponse;
import com.sboot.dto.PurchaseOrderInternalRequest;
import com.sboot.dto.PurchaseOrderInternalResponse;
import com.sboot.dto.PurchaseOrderUpdateRequest;
import com.sboot.repository.PurchaseOrderRepository;
import com.sboot.entity.*;
import com.sboot.service.PurchaseOrderService;
import com.sboot.service.PurchaseViewOrderService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.security.Principal;
import java.util.*;

@CrossOrigin(origins ="http://localhost:4200")
@RestController
@RequestMapping("/api/procurement/orders")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;
    
    @Autowired
    private PurchaseViewOrderService purchaseViewOrderService;
    
    @Autowired
    private PurchaseViewOrderService viewOrderService;
    
   
    @PostMapping("/purchase_order")
    public ResponseEntity<String> createOrder(@RequestBody PurchaseOrderCreateRequest request,Principal principal) {
        purchaseOrderService.createPurchaseOrder(request,principal);
        return ResponseEntity.ok("Purchase Order created successfully");
    }
    
    
    @PostMapping("/internal_order")
    public ResponseEntity<String> createInternalOrder( @RequestBody PurchaseOrderInternalRequest request, Principal principal )
    {
        purchaseOrderService.createInternalOrder(request, principal);
        return ResponseEntity.ok("Internal Purchase Order created successfully");
    }
    
    @PutMapping("/{orderId}/update")
    public String updateOrder(@PathVariable Long orderId, @Valid @RequestBody PurchaseOrderUpdateRequest request) {
        purchaseOrderService.updateOrderAndItems(orderId, request, null); // pass null or modify service
        return "Order updated successfully";
    }

    
    @DeleteMapping("/{orderId}/cancel")
    public String cancelOrder(@PathVariable Long orderId,Principal principal) {
        boolean cancelled = purchaseOrderService.cancelOrder(orderId, principal);
        if (cancelled) {
            return "Order cancelled successfully.";
        } else {
            return "Order not found or already processed.";
        }
    }
 
    @GetMapping("/purchase_order")
    public ResponseEntity<List<PurchaseOrderCreateResponse>> getAllPurchaseOrders() {
        List<PurchaseOrderCreateResponse> orders = purchaseViewOrderService.getAllPurchaseOrders(); // ✅ use instance
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/internal_order")
    public ResponseEntity<List<PurchaseOrderInternalResponse>> getAllInternalOrders() {
        List<PurchaseOrderInternalResponse> internalOrders = purchaseViewOrderService.getAllInternalOrders(); // ✅ use instance
        return ResponseEntity.ok(internalOrders);
    }

    @GetMapping("/purchase_order/{id}")
    public PurchaseOrderCreateResponse getPurchaseOrderById(@PathVariable Long id) {
        return viewOrderService.getPurchaseOrderById(id);
    }
    
    @GetMapping("/internal_order/{id}")
    public PurchaseOrderInternalResponse getInternalOrderById(@PathVariable Long id) {
        return viewOrderService.getInternalOrderById(id);
    }
    


    
}