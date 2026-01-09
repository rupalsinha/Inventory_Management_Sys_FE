package com.sboot.repository;

import com.sboot.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Find all payments for a specific order
    List<Payment> findByOrderId(Long orderId);

    // Find payments by status
    List<Payment> findByStatus(String status);

    // Calculate total paid amount for an order
    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.orderId = :orderId AND p.status = 'COMPLETED'")
    Double getTotalPaidAmountForOrder(@Param("orderId") Long orderId);

    // Get all completed payments for a specific order
    @Query("SELECT p FROM Payment p WHERE p.orderId = :orderId AND p.status = 'COMPLETED' ORDER BY p.paymentDate DESC")
    List<Payment> getCompletedPaymentsByOrderId(@Param("orderId") Long orderId);

    // Check if order is fully paid
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Payment p WHERE p.orderId = :orderId AND p.status = 'COMPLETED'")
    boolean hasCompletedPayments(@Param("orderId") Long orderId);
}