package com.sboot.service;

import com.sboot.dto.SupplierPaymentRequest;
import com.sboot.entity.Payment;
import com.sboot.entity.PurchaseOrder;
import com.sboot.entity.User;
import com.sboot.repository.PaymentRepository;
import com.sboot.repository.PurchaseOrderRepository;
import com.sboot.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class SupplierPaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Get order payment details including total amount and paid amount
     */
    public OrderPaymentDetails getOrderPaymentDetails(Long orderId) {
        PurchaseOrder order = purchaseOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));

        // Calculate total order amount
        double totalAmount = calculateOrderTotalAmount(order);

        // Get total paid amount
        Double paidAmount = paymentRepository.getTotalPaidAmountForOrder(orderId);
        if (paidAmount == null) {
            paidAmount = 0.0;
        }

        OrderPaymentDetails details = new OrderPaymentDetails();
        details.setOrderId(order.getPoId());
        details.setSupplierName(order.getSupplier().getSuppliersName());
        details.setTotalOrderAmount(totalAmount);
        details.setPaidAmount(paidAmount);
        details.setRemainingAmount(totalAmount - paidAmount);
        details.setOrderStatus(order.getPoDeliveryStatus());
        details.setOrderDate(order.getPoOrderDate());

        return details;
    }

    /**
     * Calculate total amount for an order
     */
    private double calculateOrderTotalAmount(PurchaseOrder order) {
        if (order.getItems() == null || order.getItems().isEmpty()) {
            return 0.0;
        }

        return order.getItems().stream()
                .mapToDouble(item -> item.getPoiQuantity() * item.getPoiCost())
                .sum();
    }

    /**
     * Process payment for supplier order
     */
    @Transactional
    public Payment processPayment(SupplierPaymentRequest request, Principal principal) {
        // Fetch the order
        PurchaseOrder order = purchaseOrderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + request.getOrderId()));

        // Verify order is for a supplier (not internal/customer order)
        if (order.getCustomer() != null) {
            throw new RuntimeException("This order is a customer order, not a supplier order. Use customer payment API.");
        }

        // Get the current user
        String username = principal.getName();
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate payment amount
        double totalAmount = calculateOrderTotalAmount(order);
        Double paidAmount = paymentRepository.getTotalPaidAmountForOrder(request.getOrderId());
        if (paidAmount == null) {
            paidAmount = 0.0;
        }

        double remainingAmount = totalAmount - paidAmount;
        if (request.getPaymentAmount() > remainingAmount) {
            throw new RuntimeException("Payment amount exceeds remaining balance. Remaining: ₹" + String.format("%.2f", remainingAmount));
        }

        // Create payment record
        Payment payment = new Payment();
        payment.setOrderId(order.getPoId());
        payment.setAmount(request.getPaymentAmount());
        payment.setStatus("COMPLETED"); // Simulate successful payment
        payment.setPaymentDate(Timestamp.valueOf(LocalDateTime.now()));
        
        // Set additional fields (these are transient, just for reference in response)
        payment.setPaymentMode(request.getPaymentMode());
        payment.setTransactionReference(generateTransactionReference());
        payment.setPaidByUserId(user.getUserId());
        payment.setRemarks(request.getRemarks());

        // Save payment
        Payment savedPayment = paymentRepository.save(payment);

        // Update order status if fully paid
        double newPaidAmount = paidAmount + request.getPaymentAmount();
        if (Math.abs(newPaidAmount - totalAmount) < 0.01) { // Check if fully paid (with small tolerance for floating point)
            order.setPoDeliveryStatus("PAID");
            purchaseOrderRepository.save(order);
        }

        return savedPayment;
    }

    /**
     * Get all payments for a specific order
     */
    public List<Payment> getPaymentsByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    /**
     * Get payment by ID
     */
    public Payment getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found with ID: " + paymentId));
    }

    /**
     * Generate a unique transaction reference
     */
    private String generateTransactionReference() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // Inner class for order payment details
    public static class OrderPaymentDetails {
        private Long orderId;
        private String supplierName;
        private Double totalOrderAmount;
        private Double paidAmount;
        private Double remainingAmount;
        private String orderStatus;
        private LocalDateTime orderDate;

        // Getters and Setters
        public Long getOrderId() {
            return orderId;
        }

        public void setOrderId(Long orderId) {
            this.orderId = orderId;
        }

        public String getSupplierName() {
            return supplierName;
        }

        public void setSupplierName(String supplierName) {
            this.supplierName = supplierName;
        }

        public Double getTotalOrderAmount() {
            return totalOrderAmount;
        }

        public void setTotalOrderAmount(Double totalOrderAmount) {
            this.totalOrderAmount = totalOrderAmount;
        }

        public Double getPaidAmount() {
            return paidAmount;
        }

        public void setPaidAmount(Double paidAmount) {
            this.paidAmount = paidAmount;
        }

        public Double getRemainingAmount() {
            return remainingAmount;
        }

        public void setRemainingAmount(Double remainingAmount) {
            this.remainingAmount = remainingAmount;
        }

        public String getOrderStatus() {
            return orderStatus;
        }

        public void setOrderStatus(String orderStatus) {
            this.orderStatus = orderStatus;
        }

        public LocalDateTime getOrderDate() {
            return orderDate;
        }

        public void setOrderDate(LocalDateTime orderDate) {
            this.orderDate = orderDate;
        }
    }
}