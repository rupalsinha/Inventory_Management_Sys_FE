package com.sboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sboot.entity.ProductionUnit;

public interface ProductionUnitRepository extends JpaRepository<ProductionUnit, Long> {

    // ✅ Find units by category name using JOIN
    @Query("select u from ProductionUnit u join u.category c where c.categoryName = :catName")
    List<ProductionUnit> findByCategoryName(@Param("catName") String catName);

    // ✅ Find optional unit by category name
    Optional<ProductionUnit> findByCategory_CategoryName(String categoryName);

    // ✅ Count units by status
    long countByStatus(String status);

    // ✅ Find all units by status
    List<ProductionUnit> findByStatus(String status);
}
