package com.sboot.dto;
 
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonInclude;
 

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductionScheduleResponse {
    private Long scheduleId;
    private Long productId;
    private String productName;
    private String categoryName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer quantity;
    private String status;
    private Long lineId;   // ✅ new
    private String lineName;
    private Long unitId;
    private String unitName;
	public ProductionScheduleResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProductionScheduleResponse(Long scheduleId, Long productId, String productName,String categoryName, LocalDate startDate,
			LocalDate endDate, Integer quantity, String status, Long lineId, String lineName, Long unitId,
			String unitName) {
		super();
		this.scheduleId = scheduleId;
		this.productId = productId;
		this.productName = productName;
		this.categoryName=categoryName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.quantity = quantity;
		this.status = status;
		this.lineId = lineId;
		this.lineName = lineName;
		this.unitId = unitId;
		this.unitName = unitName;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public Long getScheduleId() {
		return scheduleId;
	}
	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getLineId() {
		return lineId;
	}
	public void setLineId(Long lineId) {
		this.lineId = lineId;
	}
	public String getLineName() {
		return lineName;
	}
	public void setLineName(String lineName) {
		this.lineName = lineName;
	}
	public Long getUnitId() {
		return unitId;
	}
	public void setUnitId(Long unitId) {
		this.unitId = unitId;
	}
	public String getUnitName() {
		return unitName;
	}
	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}


private String errorMessage; // for custom error details

public String getErrorMessage() { return errorMessage; }
public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

}
 