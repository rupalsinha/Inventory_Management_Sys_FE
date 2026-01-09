package com.sboot.service;
 
import com.sboot.dto.PurchaseOrderCreateResponse;

import com.sboot.dto.PurchaseOrderInternalResponse;

import com.sboot.dto.PurchaseOrderItemResponse;

import com.sboot.entity.PurchaseOrder;

import com.sboot.entity.PurchaseOrderItem;

import com.sboot.repository.PurchaseOrderRepository;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import java.util.ArrayList;

import java.util.List;
 
@Service

public class PurchaseViewOrderService {
 
    @Autowired

    private PurchaseOrderRepository purchaseOrderRepository;
 
    @Transactional

    public List<PurchaseOrderCreateResponse> getAllPurchaseOrders() {

        List<PurchaseOrder> orders = purchaseOrderRepository.findAllExternalOrders(); // ✅ fetch only supplierId ≠ 4

        List<PurchaseOrderCreateResponse> response = new ArrayList<>();
 
        for (PurchaseOrder order : orders) {

            PurchaseOrderCreateResponse dto = new PurchaseOrderCreateResponse();

            dto.setPoId(order.getPoId());

            dto.setPoOrderDate(order.getPoOrderDate());

            dto.setPoExpectedDeliveryDate(order.getPoExpectedDelivery_date());

            dto.setPoDeliveryStatus(order.getPoDeliveryStatus());
 
            dto.setPoSupplierName(order.getSupplier().getSuppliersName());
 
            List<PurchaseOrderItemResponse> itemList = new ArrayList<>();

            for (PurchaseOrderItem item : order.getItems()) {

                PurchaseOrderItemResponse itemDto = new PurchaseOrderItemResponse();

                itemDto.setPoiId(item.getPoiId());

                itemDto.setQuantity(item.getPoiQuantity());

                itemDto.setCost(item.getPoiCost());
 
                if (item.getProduct() != null) {

                    itemDto.setProductId(item.getProduct().getProductsId());

                    itemDto.setProductName(item.getProduct().getProductsName());

                }
 
                itemList.add(itemDto);

            }
 
            dto.setItems(itemList);

            response.add(dto);

        }
 
        return response;

    }
 
    @Transactional

    public List<PurchaseOrderInternalResponse> getAllInternalOrders() {

        List<PurchaseOrder> orders = purchaseOrderRepository.findAllInternalOrders(); // supplierId = 4

        List<PurchaseOrderInternalResponse> response = new ArrayList<>();
 
        for (PurchaseOrder order : orders) {

            PurchaseOrderInternalResponse dto = new PurchaseOrderInternalResponse();

            dto.setPoId(order.getPoId());

            dto.setPoOrderDate(order.getPoOrderDate());

            dto.setPoExpectedDeliveryDate(order.getPoExpectedDelivery_date());

            dto.setPoDeliveryStatus(order.getPoDeliveryStatus());
 
            // 🔹 Set customer name

            if (order.getCustomer() != null) {

                dto.setCustomerName(order.getCustomer().getCustomerName());

            } else {

                dto.setCustomerName("N/A");

            }
 
            List<PurchaseOrderItemResponse> itemList = new ArrayList<>();

            for (PurchaseOrderItem item : order.getItems()) {

                PurchaseOrderItemResponse itemDto = new PurchaseOrderItemResponse();

                itemDto.setPoiId(item.getPoiId());

                itemDto.setQuantity(item.getPoiQuantity());

                itemDto.setCost(item.getPoiCost());
 
                if (item.getProduct() != null) {

                    itemDto.setProductId(item.getProduct().getProductsId());

                    itemDto.setProductName(item.getProduct().getProductsName());

                }
 
                itemList.add(itemDto);

            }
 
            dto.setItems(itemList);

            response.add(dto);

        }
 
        return response;

    }
 
    

    @Transactional

    public PurchaseOrderCreateResponse getPurchaseOrderById(Long id) {

        PurchaseOrder order = purchaseOrderRepository.findExternalOrderById(id)

                .orElseThrow(() -> new RuntimeException("External Purchase Order not found with id: " + id));
 
        PurchaseOrderCreateResponse dto = new PurchaseOrderCreateResponse();

        dto.setPoId(order.getPoId());

        dto.setPoOrderDate(order.getPoOrderDate());

        dto.setPoExpectedDeliveryDate(order.getPoExpectedDelivery_date());

        dto.setPoDeliveryStatus(order.getPoDeliveryStatus());

        dto.setPoSupplierName(order.getSupplier().getSuppliersName());
 
        List<PurchaseOrderItemResponse> itemList = new ArrayList<>();

        for (PurchaseOrderItem item : order.getItems()) {

            PurchaseOrderItemResponse itemDto = new PurchaseOrderItemResponse();

            itemDto.setPoiId(item.getPoiId());

            itemDto.setQuantity(item.getPoiQuantity());

            itemDto.setCost(item.getPoiCost());
 
            if (item.getProduct() != null) {

                itemDto.setProductId(item.getProduct().getProductsId());

                itemDto.setProductName(item.getProduct().getProductsName());

            }
 
            itemList.add(itemDto);

        }
 
        dto.setItems(itemList);

        return dto;

    }
 
    @Transactional

    public PurchaseOrderInternalResponse getInternalOrderById(Long id) {

        PurchaseOrder order = purchaseOrderRepository.findInternalOrderById(id)

                .orElseThrow(() -> new RuntimeException("Internal Purchase Order not found with id: " + id));
 
        PurchaseOrderInternalResponse dto = new PurchaseOrderInternalResponse();

        dto.setPoId(order.getPoId());

        dto.setPoOrderDate(order.getPoOrderDate());

        dto.setPoExpectedDeliveryDate(order.getPoExpectedDelivery_date());

        dto.setPoDeliveryStatus(order.getPoDeliveryStatus());
 
        // 🔹 Set customer name

        if (order.getCustomer() != null) {

            dto.setCustomerName(order.getCustomer().getCustomerName());

        } else {

            dto.setCustomerName("N/A");

        }
 
        List<PurchaseOrderItemResponse> itemList = new ArrayList<>();

        for (PurchaseOrderItem item : order.getItems()) {

            PurchaseOrderItemResponse itemDto = new PurchaseOrderItemResponse();

            itemDto.setPoiId(item.getPoiId());

            itemDto.setQuantity(item.getPoiQuantity());

            itemDto.setCost(item.getPoiCost());
 
            if (item.getProduct() != null) {

                itemDto.setProductId(item.getProduct().getProductsId());

                itemDto.setProductName(item.getProduct().getProductsName());

            }
 
            itemList.add(itemDto);

        }
 
        dto.setItems(itemList);

        return dto;

    }
 
 
}

 