package com.sboot.dto;
 
import java.time.LocalDate;
 
public class ProductionScheduleCreateRequest {
    private Long productId;
    private String productName; // ✅ new
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer quantity;
    private String performedBy;
	
    
    public ProductionScheduleCreateRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProductionScheduleCreateRequest(Long productId, String productName, LocalDate startDate, LocalDate endDate,
			Integer quantity, String performedBy) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.quantity = quantity;
		this.performedBy = performedBy;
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
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getPerformedBy() {
		return performedBy;
	}
	public void setPerformedBy(String performedBy) {
		this.performedBy = performedBy;
	}
 
    // getters and setters
    
}

