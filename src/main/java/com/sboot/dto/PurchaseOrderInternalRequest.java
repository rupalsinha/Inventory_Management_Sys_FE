package com.sboot.dto;

import java.util.List;

public class PurchaseOrderInternalRequest {

    private long customerId;   // ✅ fix name + casing
    private String priority;   // ✅ add
    private String expectedDate; // or LocalDate if you prefer
    private String notes;      // ✅ add

    private List<OrderForCustomer> items;

    // Getters & Setters
    public long getCustomerId() {
        return customerId;
    }
    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getExpectedDate() {
        return expectedDate;
    }
    public void setExpectedDate(String expectedDate) {
        this.expectedDate = expectedDate;
    }

    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<OrderForCustomer> getItems() {
        return items;
    }
    public void setItems(List<OrderForCustomer> items) {
        this.items = items;
    }
}
