package com.sboot.dto;
 
public class PurchaseOrderItemRequest {
    private Long rWId;
    private Integer quantity;
    private Double cost; 
    
	public Long getrWId() {
		return rWId;
	}
	public void setrWId(Long rWId) {
		this.rWId = rWId;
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
    
}
 
 