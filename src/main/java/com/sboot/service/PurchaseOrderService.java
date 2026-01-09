 package com.sboot.service;
 
import java.security.Principal;

import java.time.LocalDate;

import java.time.LocalDateTime;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

import java.util.List;

import java.util.Optional;

import java.util.stream.Collectors;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;

import com.sboot.dto.OrderForCustomer;
import com.sboot.dto.PurchaseOrderCreateRequest;

import com.sboot.dto.PurchaseOrderInternalRequest;

import com.sboot.dto.PurchaseOrderItemRequest;

import com.sboot.dto.PurchaseOrderUpdateRequest;
import com.sboot.entity.Customer;
import com.sboot.entity.InventoryTransaction;
import com.sboot.entity.Product;

import com.sboot.entity.PurchaseOrder;

import com.sboot.entity.PurchaseOrderItem;

import com.sboot.entity.RawMaterial;

import com.sboot.entity.Supplier;

import com.sboot.entity.User;
import com.sboot.repository.CustomerRepository;
import com.sboot.repository.InventoryTransactionRepository;
import com.sboot.repository.ProductRepository;

import com.sboot.repository.PurchaseOrderItemRepository;

import com.sboot.repository.PurchaseOrderRepository;

import com.sboot.repository.RawMaterialsRepository;

import com.sboot.repository.SupplierRepository;

import com.sboot.repository.UserRepository;
 
import jakarta.transaction.Transactional;
 
@Service

public class PurchaseOrderService {
 
    @Autowired

    private PurchaseOrderRepository purchaseOrderRepository;
 
    @Autowired 

    private PurchaseOrderItemRepository purchaseOrderItemRepository;
 
    @Autowired

    private SupplierRepository supplierRepository;
 
    @Autowired

    private ProductRepository productRepository;
 
    @Autowired

    private UserRepository userRepository;

    @Autowired

    private RawMaterialsRepository rawMaterialsRepository;

    @Autowired

    private UserService userService;
    
    @Autowired
    InvoiceServiceImpl invoiceServiceImpl;
    
    @Autowired

    private CustomerRepository customerRepository;
    
    @Autowired
    private InventoryTransactionRepository inventoryTransactionRepository;
 
 
    

//Order to supplier

//-----------------------------------------------------------------------------------------------------------------

    public ResponseEntity<String> createPurchaseOrder(PurchaseOrderCreateRequest request,Principal principal) {

        String username = principal.getName();
 
        System.out.println("Authenticated principal name: " + username);
 
        Optional<User> userOpt = userService.getUserByUsername(username);

        if (userOpt.isEmpty()) {

            // Try email lookup too

            userOpt = userService.getByEmail(username);

        }
 
        if (userOpt.isEmpty()) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");

        }
 
        User user = userOpt.get();


    	// Validate supplier

        Supplier supplier = supplierRepository.findById(request.getSupplierId())

            .orElseThrow(() -> new RuntimeException("Supplier not found"));
 
        // Create the order

        PurchaseOrder order = new PurchaseOrder();

        order.setPoOrderDate(request.getPoOrderDate() != null ? request.getPoOrderDate() : LocalDateTime.now());

        order.setPoExpectedDelivery_date(LocalDate.now().plusDays(7)  );

        order.setUser(user);
        order.setSupplier(supplier);
        order.setPoDeliveryStatus(request.getPoDeliveryStatus() != null ? request.getPoDeliveryStatus() : "PENDING");
 
        // Save order to get generated ID
        PurchaseOrder savedOrder = purchaseOrderRepository.save(order);
 
        // Save items
        for (PurchaseOrderItemRequest itemReq : request.getItems()) {
            RawMaterial rawMaterial = rawMaterialsRepository.findById(itemReq.getrWId())
                .orElseThrow(() -> new RuntimeException("Raw Material not found"));
            
            
            // Check and update stock
            int availableStock = rawMaterial.getRwQuantity();
            if (availableStock < itemReq.getQuantity()) {
                throw new IllegalArgumentException("Insufficient stock for product: " + rawMaterial.getRwName());
            }
 
            // Deduct stock
            rawMaterial.setRwQuantity(availableStock - itemReq.getQuantity());
            rawMaterialsRepository.save(rawMaterial);
 
            
 
            PurchaseOrderItem item = new PurchaseOrderItem();
            item.setPurchaseOrder(savedOrder);
//            item.setRawMaterial(rawMaterial);
//            item.setProduct(rawMaterial.getRwId());
            
            
            
            item.setPoiQuantity(itemReq.getQuantity());
            item.setPoiCost(itemReq.getCost());
 
            purchaseOrderItemRepository.save(item);
        }
        
        return ResponseEntity.ok("Order Placed successfully.");
        
    }
//-----------------------------------------------------------------------------------------------------------------
   //customer order...................
    
    public void createInternalOrder(PurchaseOrderInternalRequest request, Principal principal) {
        String createdByUsername = principal.getName();
        User createdByUser = userRepository.findByEmail(createdByUsername)
                .orElseThrow(() -> new RuntimeException("Creator user not found"));
 
        // 🔹 Fetch the Customer using customerId from request
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + request.getCustomerId()));
 
        Supplier inventoryManagerSupplier = supplierRepository.findBySuppliersName("BGSW")
                .orElseThrow(() -> new RuntimeException("Inventory Manager supplier not found"));
 
        PurchaseOrder order = new PurchaseOrder();
        order.setPoOrderDate(LocalDateTime.now());
        order.setPoExpectedDelivery_date(LocalDate.now().plusDays(3));
        order.setPoDeliveryStatus("PENDING");
        order.setSupplier(inventoryManagerSupplier);
        order.setUser(createdByUser);
        order.setCustomer(customer); // 🔹 Set the customer reference
 
        
        
        PurchaseOrder savedOrder = purchaseOrderRepository.save(order);

     // Initialize items list
     List<PurchaseOrderItem> orderItems = new ArrayList<>();

     for (OrderForCustomer itemReq : request.getItems()) {
         Product product = productRepository.findById(itemReq.getProductsId())
                 .orElseThrow(() -> new RuntimeException("Product not found"));

         int availableStock = product.getProductsQuantity();
         if (availableStock < itemReq.getQuantity()) {
             throw new IllegalArgumentException("Insufficient stock for product: " + product.getProductsName());
         }

         product.setProductsQuantity(availableStock - itemReq.getQuantity());
         productRepository.save(product);

         PurchaseOrderItem item = new PurchaseOrderItem();
         item.setPurchaseOrder(savedOrder);
         item.setProduct(product);
         item.setPoiQuantity(itemReq.getQuantity());
         item.setPoiCost(product.getProductsUnitPrice());

         purchaseOrderItemRepository.save(item);

         orderItems.add(item);  // add to the list
     }

     // Set items list to purchase order
     savedOrder.setItems(orderItems);

     // Now you can safely generate invoice
     invoiceServiceImpl.sendInvoiceEmail(savedOrder.getPoId());

        
        
        	
    }
 
    
  
    
  //-----------------------------------------------------------------------------------------------------------------
 
    //update order
       
    @Transactional
    public void updateOrderAndItems(Long orderId, PurchaseOrderUpdateRequest request, String username) {
        PurchaseOrder order = purchaseOrderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
 
        // Allow update only for pending orders
        if (!"PENDING".equalsIgnoreCase(order.getPoDeliveryStatus())) {
            throw new RuntimeException("Only PENDING orders can be updated.");
        }
        
        boolean isDispatchOnlyUpdate =
                request.getNewDeliveryStatus() != null
                && "DISPATCHED".equalsIgnoreCase(request.getNewDeliveryStatus())
                && (request.getNewExpectedDeliveryDate() == null)
                && (request.getItems() == null || request.getItems().isEmpty());

            // Case 1: Dispatch-only update → log inventory transactions
            if (isDispatchOnlyUpdate) {
                order.setPoDeliveryStatus("DISPATCHED");

                for (PurchaseOrderItem item : order.getItems()) {
                    Product product = item.getProduct();

                    // Create transaction entry (no stock deduction here)
                    InventoryTransaction tx = new InventoryTransaction();
                    tx.setItProductId(product.getProductsId());
                    tx.setItPerformedBy(username);
                    tx.setItTransactionDate(new Date());
                    tx.setItTransactionType("CUSTOMER_ORDER_DISPATCHED");
                    tx.setItQuantity(item.getPoiQuantity());

                    inventoryTransactionRepository.save(tx);
                }

                purchaseOrderRepository.save(order);
                return;
            }

 
        // Update delivery date
        if (request.getNewExpectedDeliveryDate() != null) {
            order.setPoExpectedDelivery_date(request.getNewExpectedDeliveryDate());
        }
 
        // Update delivery status
        if (request.getNewDeliveryStatus() != null) {
            order.setPoDeliveryStatus(request.getNewDeliveryStatus());
        }
 
        // Update each item and adjust stock
        if (request.getItems() != null) {
            for (PurchaseOrderUpdateRequest.ItemUpdateRequest itemUpdate : request.getItems()) {
 
                PurchaseOrderItem item = purchaseOrderItemRepository.findById(itemUpdate.getItemId())
                    .orElseThrow(() -> new RuntimeException("Order item not found: " + itemUpdate.getItemId()));
 
                Product product = item.getProduct();
                int oldQty = item.getPoiQuantity();
                Integer newQty = itemUpdate.getNewQuantity();
 
                if (newQty != null && newQty != oldQty) {
                    int diff = newQty - oldQty;
 
                    // Increase in quantity: subtract more from stock
                    if (diff > 0) {
                        if (product.getProductsQuantity() < diff) {
                            throw new RuntimeException("Insufficient stock for product: " + product.getProductsName());
                        }
                        product.setProductsQuantity(product.getProductsQuantity() - diff);
                    }
 
                    // Decrease in quantity: return to stock
                    else if (diff < 0) {
                        product.setProductsQuantity(product.getProductsQuantity() + Math.abs(diff));
                    }
 
                    item.setPoiQuantity(newQty);
                    productRepository.save(product);
                }
 
                if (itemUpdate.getNewCost() != null) {
                    item.setPoiCost(itemUpdate.getNewCost());
                }
 
                purchaseOrderItemRepository.save(item);
            }
        }
 
        // Optional metadata update
//        order.setPoLastUpdatedBy(username);
//        order.setPoLastUpdatedOn(LocalDateTime.now());
 
        purchaseOrderRepository.save(order);
    }
 
 
    
    //----------------------------------------------------------------------------------------------------
    //cancel order
      
    @Transactional
    public boolean cancelOrder(Long orderId, Principal principal) {
        Optional<PurchaseOrder> optionalOrder = purchaseOrderRepository.findById(orderId);
 
        if (optionalOrder.isPresent()) {
            PurchaseOrder order = optionalOrder.get();
 

 
            // Only allow cancelling PENDING orders
            if (!"PENDING".equalsIgnoreCase(order.getPoDeliveryStatus())) {
                throw new RuntimeException("Only PENDING orders can be cancelled.");
            }
 
            // Return item quantities to stock
            List<PurchaseOrderItem> items = purchaseOrderItemRepository.findByPurchaseOrder(order);
            for (PurchaseOrderItem item : items) {
                Product product = item.getProduct();
                int qty = item.getPoiQuantity();
 
                // Add back the quantity to the product's stock
                product.setProductsQuantity(product.getProductsQuantity() + qty);
                productRepository.save(product);
            }
 
            // Set status as CANCELLED
            order.setPoDeliveryStatus("CANCELLED");
            purchaseOrderRepository.save(order);
            return true;
        }
 
        return false;
    }
 
    private Long generateId() {
        return System.currentTimeMillis();
    }
 
    private Long generateItemId() {
        return System.nanoTime();
    }
 
	public PurchaseOrder save(PurchaseOrder order) {
		// TODO Auto-generated method stub
		return purchaseOrderRepository.save(order);
	}
	
}
 
 