package com.sboot.dto;
 
import java.time.LocalDate;
 
public class ProductionScheduleDTO {
    private Long psId;
    private Long psProductId;
    private LocalDate psStartDate;
    private LocalDate psEndDate;
    private Integer psQuantity;
    private String psStatus;
 
    // Getters & Setters
    public Long getPsId() { return psId; }
    public void setPsId(Long psId) { this.psId = psId; }
 
    public Long getPsProductId() { return psProductId; }
    public void setPsProductId(Long psProductId) { this.psProductId = psProductId; }
 
    public LocalDate getPsStartDate() { return psStartDate; }
    public void setPsStartDate(LocalDate psStartDate) { this.psStartDate = psStartDate; }
 
    public LocalDate getPsEndDate() { return psEndDate; }
    public void setPsEndDate(LocalDate psEndDate) { this.psEndDate = psEndDate; }
 
    public Integer getPsQuantity() { return psQuantity; }
    public void setPsQuantity(Integer psQuantity) { this.psQuantity = psQuantity; }
 
    public String getPsStatus() { return psStatus; }
    public void setPsStatus(String psStatus) { this.psStatus = psStatus; }
}
 
 