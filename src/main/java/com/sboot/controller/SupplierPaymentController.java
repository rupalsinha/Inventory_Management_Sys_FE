package com.sboot.controller;

import com.sboot.dto.SupplierPaymentRequest;
import com.sboot.entity.Payment;
import com.sboot.service.SupplierPaymentService;
import com.sboot.service.SupplierPaymentService.OrderPaymentDetails;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/procurement/payments")
public class SupplierPaymentController {

    @Autowired
    private SupplierPaymentService supplierPaymentService;

    /**
     * Get payment details for an order
     * This will be called when user clicks the payment button to show order details
     * 
     * Example: GET /api/procurement/payments/order/123/details
     */
    @GetMapping("/order/{orderId}/details")
    public ResponseEntity<?> getOrderPaymentDetails(@PathVariable Long orderId) {
        try {
            OrderPaymentDetails details = supplierPaymentService.getOrderPaymentDetails(orderId);
            return ResponseEntity.ok(details);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    /**
     * Process payment for supplier order
     * This will be called when user clicks "Pay Now" button
     * 
     * Example POST body:
     * {
     *   "orderId": 123,
     *   "paymentAmount": 5000.00,
     *   "paymentMode": "UPI",
     *   "remarks": "Payment for raw materials"
     * }
     */
    @PostMapping("/pay")
    public ResponseEntity<Map<String, Object>> processPayment(
            @Valid @RequestBody SupplierPaymentRequest request,
            Principal principal) {
        try {
            Payment payment = supplierPaymentService.processPayment(request, principal);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Payment completed successfully!");
            response.put("paymentId", payment.getId());
            response.put("orderId", payment.getOrderId());
            response.put("transactionReference", payment.getTransactionReference());
            response.put("paymentAmount", payment.getAmount());
            response.put("paymentMode", payment.getPaymentMode());
            response.put("paymentDate", payment.getPaymentDate());
            response.put("status", payment.getStatus());

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Payment failed: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    /**
     * Get all payments for a specific order
     * 
     * Example: GET /api/procurement/payments/order/123
     */
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Payment>> getPaymentsByOrderId(@PathVariable Long orderId) {
        List<Payment> payments = supplierPaymentService.getPaymentsByOrderId(orderId);
        return ResponseEntity.ok(payments);
    }

    /**
     * Get payment details by payment ID
     * 
     * Example: GET /api/procurement/payments/456
     */
    @GetMapping("/{paymentId}")
    public ResponseEntity<?> getPaymentById(@PathVariable Long paymentId) {
        try {
            Payment payment = supplierPaymentService.getPaymentById(paymentId);
            return ResponseEntity.ok(payment);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}