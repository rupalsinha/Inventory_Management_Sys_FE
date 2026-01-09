package com.sboot.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.sboot.entity.PurchaseOrderItem;

public class PurchaseOrderInternalResponse {

    private Long poId;
    private LocalDateTime poOrderDate;
    private LocalDate poExpectedDeliveryDate;
    private String poDeliveryStatus;
    //private List<PurchaseOrderItem> items; // include item details
    private List<PurchaseOrderItemResponse> items;
    
    private String customerName;
    
    // Getters and Setters

    public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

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

    public List<PurchaseOrderItemResponse> getItems() {
        return items;
    }

    public void setItems(List<PurchaseOrderItemResponse> items) {
        this.items = items;
    }
}
