package com.sboot.dto;
 
import java.time.LocalDate;
 
public class ProductionReportRequest {
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; // optional filter
    private Long productId; // optional filter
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
 
    // getters and setters
}

