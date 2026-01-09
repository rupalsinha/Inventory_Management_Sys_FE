

package com.sboot.dto;

import java.time.LocalDate;

public class ProductionScheduleDeadlineDTO {
    private Long psId;
    private Long psProductId;
    private LocalDate psDeadline;
    private String psStatus;
    private Integer psQuantity;

    public ProductionScheduleDeadlineDTO(Long psId, Long psProductId, LocalDate psDeadline, String psStatus, Integer psQuantity) {
        this.psId = psId;
        this.psProductId = psProductId;
        this.psDeadline = psDeadline;
        this.psStatus = psStatus;
        this.psQuantity = psQuantity;
    }

    // Getters
    public Long getPsId() { return psId; }
    public Long getPsProductId() { return psProductId; }
    public LocalDate getPsDeadline() { return psDeadline; }
    public String getPsStatus() { return psStatus; }
    public Integer getPsQuantity() { return psQuantity; }
}
