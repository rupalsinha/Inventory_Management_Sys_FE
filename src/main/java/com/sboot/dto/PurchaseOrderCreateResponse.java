package com.sboot.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.sboot.entity.PurchaseOrderItem;

public class PurchaseOrderCreateResponse {

    private Long poId;
    private LocalDateTime poOrderDate;
    private LocalDate poExpectedDeliveryDate;
    private String poDeliveryStatus;
    private String poSupplierName;
    //private List<PurchaseOrderItem> items; // include item details
    private List<PurchaseOrderItemResponse> items; // instead of entity-based items


    // Getters and Setters

    public Long getPoId() {
        return poId;
    }

    public void setPoId(Long poId) {
        this.poId = poId;
    }

    public LocalDateTime getPoOrderDate() {
        return poOrderDate;
    }

    public void setPoOrderDate(LocalDateTime poOrderDate) {
        this.poOrderDate = poOrderDate;
    }

    public LocalDate getPoExpectedDeliveryDate() {
        return poExpectedDeliveryDate;
    }

    public void setPoExpectedDeliveryDate(LocalDate poExpectedDeliveryDate) {
        this.poExpectedDeliveryDate = poExpectedDeliveryDate;
    }

    public String getPoDeliveryStatus() {
        return poDeliveryStatus;
    }

    public void setPoDeliveryStatus(String poDeliveryStatus) {
        this.poDeliveryStatus = poDeliveryStatus;
    }

    public String getPoSupplierName() {
        return poSupplierName;
    }

    public void setPoSupplierName(String poSupplierName) {
        this.poSupplierName = poSupplierName;
    }

    public List<PurchaseOrderItemResponse> getItems() {
        return items;
    }

    public void setItems(List<PurchaseOrderItemResponse> items) {
        this.items = items;
    }
}
