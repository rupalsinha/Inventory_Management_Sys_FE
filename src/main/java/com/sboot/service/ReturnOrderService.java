package com.sboot.service;


import java.time.LocalDate;

import java.util.Date;

import java.util.List;

import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.sboot.entity.*;
import com.sboot.repository.*;

import jakarta.transaction.Transactional;
 
@Service

public class ReturnOrderService {
 
    @Autowired

    private ReturnOrderRepository returnRepo;
 
    @Autowired

    private ReturnOrderItemRepository itemRepo;
 
    @Autowired

    private InventoryTransactionRepository inventoryRepo;
 
    @Autowired

    private ProductRepository productRepository;
 
    @Autowired

    private PurchaseOrderItemRepository purchaseOrderItemRepo;
 
    /**

     * Creates a return order along with its items, after validating quantity constraints.

     */

    @Transactional

    public ResponseEntity<?> createReturn(ReturnOrder returnOrder, List<ReturnOrderItem> items) {

        // Set metadata fields
    	
    	//.............................
    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean isProcurementOfficer = authentication.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .anyMatch(role -> role.equals("ROLE_PROCUREMENT_OFFICER")); // Match the role name in your system

        if (!isProcurementOfficer) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("Only Procurement Officers can create return orders.");
        }

    	
    	//..............................

        returnOrder.setRoReturnDate(LocalDate.now());

        returnOrder.setRoStatus("PENDING");
 
        // Save the return order

        ReturnOrder savedOrder = returnRepo.save(returnOrder);
 
        // Validate and save each return item

        for (ReturnOrderItem item : items) {

            item.setRoiReturnOrderId(savedOrder.getRoId()); // Link item to return order
 
            // Validate return quantity vs PO item

            ResponseEntity<String> validationResponse = validateReturnItem(returnOrder, item);

            if (validationResponse != null) return validationResponse;
 
            // Save item and record inventory movement

            itemRepo.save(item);

            recordInventory(item.getRoiProductId(), item.getRoiQuantity(), returnOrder.getRoReturnedBy());

        }
 
        return ResponseEntity.ok(savedOrder);

    }
 
    /**

     * Validates if the return quantity for a product does not exceed the original ordered quantity.

     */

    private ResponseEntity<String> validateReturnItem(ReturnOrder returnOrder, ReturnOrderItem item) {

        Long poId = returnOrder.getRoPurchaseOrderId();

        Long productId = item.getRoiProductId();

        String userId = returnOrder.getRoReturnedBy();

        int returnQty = item.getRoiQuantity();
 
        // Fetch ordered quantity for the given PO and product

        Optional<Integer> orderedQtyOpt = purchaseOrderItemRepo.findOrderedQuantity(productId, poId);

        if (orderedQtyOpt.isEmpty()) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)

                    .body("No PO item found for Product ID " + productId + " in PO ID " + poId);

        }
 
        int orderedQty = orderedQtyOpt.get();
 
        // Get already returned quantity by the same user

        Integer alreadyReturnedQty = itemRepo.getTotalReturnedQtyByUserAndPO(poId, productId, userId);

        int totalReturned = (alreadyReturnedQty == null ? 0 : alreadyReturnedQty) + returnQty;
 
        // Check if total return exceeds original order

        if (totalReturned > orderedQty) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)

                    .body("Return quantity for Product ID " + productId + " exceeds ordered quantity (" + orderedQty + ")");

        }
 
        return null; // Valid return item

    }
 
    /**

     * Approves a return order and performs inventory update logic.

     */

    @Transactional

    public ResponseEntity<?> approveReturn(Long returnOrderId) {

        // Fetch the return order

        Optional<ReturnOrder> optionalOrder = returnRepo.findById(returnOrderId);

        if (optionalOrder.isEmpty()) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Return order not found");

        }
 
        ReturnOrder returnOrder = optionalOrder.get();
 
        // Check if already approved

        if ("APPROVED".equalsIgnoreCase(returnOrder.getRoStatus())) {

            return ResponseEntity.badRequest().body("Return order is already approved.");

        }
 
        // Update status to APPROVED

        returnOrder.setRoStatus("APPROVED");

        returnRepo.save(returnOrder);
 
        // Process all items in the return order

        List<ReturnOrderItem> items = itemRepo.findByRoiReturnOrderId(returnOrderId);

        for (ReturnOrderItem item : items) {

            processReturnItem(item, returnOrder.getRoReturnedBy());

        }
 
        return ResponseEntity.ok("Return order approved successfully.");

    }
 
    /**

     * Processes a single return order item: records inventory and updates stock if applicable.

     */

    private void processReturnItem(ReturnOrderItem item, String userId) {

        Long productId = item.getRoiProductId();

        int quantity = item.getRoiQuantity();

        String condition = item.getRoiConditionNote();
 
        // Fetch product details

        Optional<Product> optionalProduct = productRepository.findById(productId);

        if (optionalProduct.isEmpty()) return;
 
        Product product = optionalProduct.get();
 
        // Record inventory return

        recordInventory(productId, quantity, userId);
 
        // Restock product if it's not damaged  (i.e., it's inventory stock)

        if (!"DAMAGED".equalsIgnoreCase(condition) ) {

            product.setProductsQuantity(product.getProductsQuantity() + quantity);

            productRepository.save(product);

        }
 
    }
 
    /**

     * Records a return transaction in the inventory log.

     */

    private void recordInventory(Long productId, int quantity, String userId) {

        InventoryTransaction txn = new InventoryTransaction();

        txn.setItProductId(productId);

        txn.setItQuantity(quantity);

        txn.setItTransactionType("RETURN");

        txn.setItPerformedBy(userId);

        txn.setItTransactionDate(new Date());

        inventoryRepo.save(txn);

    }

}

 
