package com.sboot.service;

import com.sboot.entity.ProductionUnit;
import com.sboot.repository.ProductionUnitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackProductionProgressService {

    private final ProductionUnitRepository unitRepo;

    public TrackProductionProgressService(ProductionUnitRepository unitRepo) {
        this.unitRepo = unitRepo;
    }

    /**
     * ✅ Get all production units
     */
    public List<ProductionUnit> getAllUnits() {
        return unitRepo.findAll();
    }

    /**
     * ✅ Get unit by ID
     */
    public ProductionUnit getUnitById(Long id) {
        return unitRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Unit not found with ID: " + id));
    }

    /**
     * ✅ Update the status of a unit
     */
    public ProductionUnit updateStatus(Long unitId, String status) {
        ProductionUnit unit = getUnitById(unitId);
        unit.setStatus(status);
        return unitRepo.save(unit);
    }

    /**
     * ✅ Get units by their status
     */
    public List<ProductionUnit> getUnitsByStatus(String status) {
        return unitRepo.findByStatus(status);
    }
}
