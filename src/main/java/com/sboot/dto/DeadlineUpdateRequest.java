package com.sboot.dto;

import java.time.LocalDate;

public class DeadlineUpdateRequest {
    private LocalDate deadline;

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
}
