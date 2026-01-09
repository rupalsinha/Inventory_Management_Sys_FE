package com.sboot.repository;

import com.sboot.entity.*;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseOrderItemRepository extends JpaRepository<PurchaseOrderItem, Long> {
	
	List<PurchaseOrderItem> findByPurchaseOrder(PurchaseOrder order);

	@Query("SELECT i.poiQuantity FROM PurchaseOrderItem i WHERE i.product.productsId = :productId AND i.purchaseOrder.poId = :poId")
	Optional<Integer> findOrderedQuantity(@Param("productId") Long productId, @Param("poId") Long poId);

}

