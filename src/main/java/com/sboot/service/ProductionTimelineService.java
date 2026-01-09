package com.sboot.service;
 
import com.sboot.dto.ProductionScheduleDTO;

import com.sboot.entity.ProductionSchedule;

import com.sboot.repository.ProductionScheduleRepository;

import jakarta.persistence.criteria.Predicate;

import org.springframework.stereotype.Service;
 
import java.time.LocalDate;

import java.util.List;

import java.util.stream.Collectors;
 
@Service

public class ProductionTimelineService {
 
    private final ProductionScheduleRepository repository;
 
    public ProductionTimelineService(ProductionScheduleRepository repository) {

        this.repository = repository;

    }
 
    public List<ProductionScheduleDTO> filterSchedules(Long productId, LocalDate startDate,

                                                       LocalDate endDate, Integer quantity, String status) {

        return repository.findAll((root, query, cb) -> {

            Predicate predicate = cb.conjunction();
 
            if (productId != null) {

                predicate = cb.and(predicate, cb.equal(root.get("psProductId"), productId));

            }

            if (startDate != null) {

                predicate = cb.and(predicate, cb.greaterThanOrEqualTo(root.get("psStartDate"), startDate));

            }

            if (endDate != null) {

                predicate = cb.and(predicate, cb.lessThanOrEqualTo(root.get("psEndDate"), endDate));

            }

            if (quantity != null) {

                predicate = cb.and(predicate, cb.equal(root.get("psQuantity"), quantity));

            }

            if (status != null && !status.isEmpty()) {

                predicate = cb.and(predicate, cb.equal(root.get("psStatus"), status));

            }
 
            return predicate;

        }).stream().map(this::mapToDTO).collect(Collectors.toList());

    }
 
    private ProductionScheduleDTO mapToDTO(ProductionSchedule ps) {

        ProductionScheduleDTO dto = new ProductionScheduleDTO();

        dto.setPsId(ps.getPsId());

        dto.setPsProductId(ps.getPsProductId());

        dto.setPsStartDate(ps.getPsStartDate());

        dto.setPsEndDate(ps.getPsEndDate());

        dto.setPsQuantity(ps.getPsQuantity());

        dto.setPsStatus(ps.getPsStatus());

        return dto;

    }

}

 