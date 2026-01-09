package com.sboot.dto;

import java.time.LocalDate;

public class ProductionScheduleReportFilterDTO {
    private Long productId;      // optional filter
    private String status;       // CREATED, IN_PROGRESS, COMPLETED
    private LocalDate startDate; // optional filter
    private LocalDate endDate;   // optional filter

    // Getters & Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}
