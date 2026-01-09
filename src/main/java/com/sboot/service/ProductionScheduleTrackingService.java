package com.sboot.service;

import com.sboot.dto.ProductionScheduleTrackingResponse;
import com.sboot.entity.ProductionSchedule;
import com.sboot.repository.ProductionScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductionScheduleTrackingService {

    @Autowired
    private ProductionScheduleRepository repository;

    // Get all production schedules
    public List<ProductionScheduleTrackingResponse> getAllProductionOrders() {
        List<ProductionSchedule> schedules = repository.findAll();
        return schedules.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get by ID
    public Optional<ProductionScheduleTrackingResponse> getProductionOrderById(Long id) {
        Optional<ProductionSchedule> schedule = repository.findById(id);
        return schedule.map(this::mapToResponse);
    }

    // Map entity to DTO
    private ProductionScheduleTrackingResponse mapToResponse(ProductionSchedule ps) {
        ProductionScheduleTrackingResponse dto = new ProductionScheduleTrackingResponse();
        dto.setScheduleId(ps.getPsId());
        dto.setProductId(ps.getPsProductId());

        // Safely get product name
        if (ps.getProduct() != null) {
            // Replace getProductName() with the actual getter in your Product entity if different
            dto.setProductName(ps.getProduct().getProductsName());
        } else {
            dto.setProductName(null);
        }

        dto.setQuantity(ps.getPsQuantity());
        dto.setStartDate(ps.getPsStartDate());
        dto.setEndDate(ps.getPsEndDate());
        dto.setStatus(ps.getPsStatus());

        return dto;
    }
}
