package com.sboot.dto;

public class PurchaseOrderItemResponse {
    private Long poiId;
    private Integer quantity;
    private Double cost;
    private Long productId;
    private String productName;
	public Long getPoiId() {
		return poiId;
	}
	public void setPoiId(Long poiId) {
		this.poiId = poiId;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Double getCost() {
		return cost;
	}
	public void setCost(Double cost) {
		this.cost = cost;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}

    // Getters & setters
}
