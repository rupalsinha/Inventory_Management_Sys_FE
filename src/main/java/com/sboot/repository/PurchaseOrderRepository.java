package com.sboot.repository;

import com.sboot.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
	
    List<PurchaseOrder> findByPoOrderDateBetweenAndPoDeliveryStatus(Date start, Date end, String status);

    // All purchase orders (those with supplierId present)
    @Query("SELECT po FROM PurchaseOrder po WHERE po.supplier.suppliersId <> 4")
    List<PurchaseOrder> findAllExternalOrders();

    @Query("SELECT po FROM PurchaseOrder po WHERE po.supplier.suppliersId = 4")
    List<PurchaseOrder> findAllInternalOrders();
    
    @Query("SELECT po FROM PurchaseOrder po WHERE po.poId = :id AND po.supplier.suppliersId <> 4")
    Optional<PurchaseOrder> findExternalOrderById(Long id);

    @Query("SELECT po FROM PurchaseOrder po WHERE po.poId = :id AND po.supplier.suppliersId = 4")
    Optional<PurchaseOrder> findInternalOrderById(Long id);
    
    // Total Customer Orders (supplierId = 4)
    @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.supplier.suppliersId = 4")
    long countCustomerOrders();

    // Delivered Customer Orders
    @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.supplier.suppliersId = 4 AND p.poDeliveryStatus = 'Delivered'")
    long countDeliveredCustomerOrders();

    // Total Supplier Orders (supplierId != 4)
    @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.supplier.suppliersId <> 4")
    long countSupplierOrders();

    // Delivered Supplier Orders
    @Query("SELECT COUNT(p) FROM PurchaseOrder p WHERE p.supplier.suppliersId <> 4 AND p.poDeliveryStatus = 'Delivered'")
    long countDeliveredSupplierOrders();

}






 
