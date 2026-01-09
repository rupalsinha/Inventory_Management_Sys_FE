package com.sboot.dto;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public class PurchaseOrderCreateRequest {
    private Long itemId;
    private Long productId;
    private int quantity;
    private double unitPrice;
    private Long supplierId;
    private Date poExpectedDelivery_Date;
    private LocalDateTime poOrderDate;
    private String poDeliveryStatus;
    private List<PurchaseOrderItemRequest> items;
	public Long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}

	public String getPoDeliveryStatus() {
		return poDeliveryStatus;
	}
	public void setPoDeliveryStatus(String poDeliveryStatus) {
		this.poDeliveryStatus = poDeliveryStatus;
	}
	public Date getPoExpectedDelivery_Date() {
		return poExpectedDelivery_Date;
	}
	public void setPoExpectedDelivery_Date(Date poExpectedDelivery_Date) {
		this.poExpectedDelivery_Date = poExpectedDelivery_Date;
	}
	public List<PurchaseOrderItemRequest> getItems() {
		return items;
	}
	public void setItems(List<PurchaseOrderItemRequest> items) {
		this.items = items;
	}
	public LocalDateTime getPoOrderDate() {
		return poOrderDate;
	}
	public void setPoOrderDate(LocalDateTime poOrderDate) {
		this.poOrderDate = poOrderDate;
	}
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

    // Getters and setters
}
