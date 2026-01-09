package com.sboot.dto;

import com.sboot.entity.Product;
import com.sboot.entity.PurchaseOrder;
import com.sboot.entity.PurchaseOrderItem;
import java.util.List;

public class OrderRequest {
    private PurchaseOrder order;
    private List<PurchaseOrderItem> items;
    
    
	public PurchaseOrder getOrder() {
		return order;
	}
	public void setOrder(PurchaseOrder order) {
		this.order = order;
	}
	public List<PurchaseOrderItem> getItems() {
		return items;
	}
	public void setItems(List<PurchaseOrderItem> items) {
		this.items = items;
	}

    // Getters and Setters
}
