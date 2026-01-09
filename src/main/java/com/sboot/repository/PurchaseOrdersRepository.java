package com.sboot.repository;
 
import java.util.List;
 
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;
 
import com.sboot.entity.PurchaseOrder;
 
@Repository

public interface PurchaseOrdersRepository extends JpaRepository<PurchaseOrder, Long> {

	List<PurchaseOrder> findByPoDeliveryStatusNot(String status);

}