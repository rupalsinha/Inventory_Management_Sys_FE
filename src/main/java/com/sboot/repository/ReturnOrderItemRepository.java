package com.sboot.repository;

import java.util.List;
 
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;

import com.sboot.entity.ReturnOrderItem;


public interface ReturnOrderItemRepository extends JpaRepository<ReturnOrderItem, Long> {

    // ❌ Removed: findDuplicatePendingReturnsForUser — not needed anymore

    // ✅ Sum of return quantity by user + PO + product

    @Query("SELECT SUM(i.roiQuantity) FROM ReturnOrderItem i " +

           "JOIN ReturnOrder r ON i.roiReturnOrderId = r.roId " +

           "WHERE r.roPurchaseOrderId = :poId " +

           "AND i.roiProductId = :productId " +

           "AND r.roReturnedBy = :userId " +

           "AND r.roStatus IN ('PENDING', 'APPROVED')")

    Integer getTotalReturnedQtyByUserAndPO(@Param("poId") Long poId,

                                           @Param("productId") Long productId,

                                           @Param("userId") String userId);

    List<ReturnOrderItem> findByRoiReturnOrderId(Long roiReturnOrderId);
 
}
 
