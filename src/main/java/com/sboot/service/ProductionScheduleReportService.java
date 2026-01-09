package com.sboot.service;

import com.sboot.dto.ProductionScheduleReportDTO;
import com.sboot.dto.ProductionScheduleReportFilterDTO;
import com.sboot.entity.ProductionSchedule;
import com.sboot.repository.ProductionScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductionScheduleReportService {

    private final ProductionScheduleRepository scheduleRepository;

    public ProductionScheduleReportService(ProductionScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }



    public List<ProductionScheduleReportDTO> getProductionScheduleReport(ProductionScheduleReportFilterDTO filter) {
        List<ProductionSchedule> schedules = scheduleRepository.findAll();

        return schedules.stream()
                .filter(ps -> filter.getProductId() == null || ps.getPsProductId().equals(filter.getProductId()))
                .filter(ps -> filter.getStatus() == null || filter.getStatus().isBlank() 
                            || ps.getPsStatus().equalsIgnoreCase(filter.getStatus()))
                .filter(ps -> {
                    if (filter.getStartDate() == null && filter.getEndDate() == null) return true;
                    boolean afterStart = filter.getStartDate() == null || !ps.getPsStartDate().isBefore(filter.getStartDate());
                    boolean beforeEnd = filter.getEndDate() == null || !ps.getPsEndDate().isAfter(filter.getEndDate());
                    return afterStart && beforeEnd;
                })
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    
    private ProductionScheduleReportDTO mapToDTO(ProductionSchedule ps) {
        ProductionScheduleReportDTO dto = new ProductionScheduleReportDTO();
        dto.setScheduleId(ps.getPsId());
        dto.setProductId(ps.getPsProductId());
        dto.setProductName(ps.getProduct() != null ? ps.getProduct().getProductsName() : null);
        dto.setStartDate(ps.getPsStartDate());
        dto.setEndDate(ps.getPsEndDate());
        dto.setQuantity(ps.getPsQuantity());
        dto.setStatus(ps.getPsStatus());
        return dto;
    }
}
