package com.sboot.dto;

import java.util.List;
import java.util.Map;

public class ProductionDashboardMetrics {
	private long totalOrders;
    private long totalUnits;

    private int totalRawMaterialStock;
    private List<ProductionScheduleDeadlineDTO> deadlines;
    private Map<Long, Integer> rawMaterialStockByProduct;
    

    // Getters and setters
    public long getTotalOrders() { return totalOrders; }
    public void setTotalOrders(long totalOrders) { this.totalOrders = totalOrders; }

    public long getTotalUnits() { return totalUnits; }
    public void setTotalUnits(long totalUnits) { this.totalUnits = totalUnits; }

    public Map<Long, Integer> getRawMaterialStockByProduct() {
        return rawMaterialStockByProduct;
    }
    public void setRawMaterialStockByProduct(Map<Long, Integer> rawMaterialStockByProduct) {
        this.rawMaterialStockByProduct = rawMaterialStockByProduct;
    }

    public List<ProductionScheduleDeadlineDTO> getDeadlines() { return deadlines; }
    public void setDeadlines(List<ProductionScheduleDeadlineDTO> deadlines) { this.deadlines = deadlines; }
}