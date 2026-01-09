package com.sboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sboot.entity.ProductionLine;

public interface ProductionLineRepository extends JpaRepository<ProductionLine, Long> {
List<ProductionLine> findByProductionUnitUnitIdOrderByLineIdAsc(Long unitId);


@Query("select sum(ps.psQuantity) from ProductionSchedule ps where ps.productionLine.lineId = :lineId and ps.psStatus in ('CREATED','IN_PROGRESS')")
Integer sumAllocatedForLine(@Param("lineId") Long lineId);
}