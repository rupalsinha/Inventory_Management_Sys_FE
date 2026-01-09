package com.sboot.repository;

import com.sboot.dto.ProductionScheduleTrackingResponse;
import com.sboot.entity.ProductionSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductionScheduleRepository extends JpaRepository<ProductionSchedule, Long>, JpaSpecificationExecutor<ProductionSchedule> {

    // ✅ Find an open production order (status CREATED or IN_PROGRESS) for a given product
    @Query("SELECT ps FROM ProductionSchedule ps " +
           "WHERE ps.psProductId = :productId " +
           "AND ps.psStatus IN ('CREATED', 'IN_PROGRESS')")
    Optional<ProductionSchedule> findOpenProductionOrder(@Param("productId") Long productId);

    // ✅ Fetch all schedules
    @Query("SELECT ps FROM ProductionSchedule ps")
    List<ProductionSchedule> getAllSchedules();

    // ✅ Find by status - returns entities
    List<ProductionSchedule> findByPsStatus(String status);

    // ✅ Find by status (DTO-based tracking response)
    Collection<ProductionScheduleTrackingResponse> findTrackingByPsStatus(String status);

    // ✅ Count by product + status list
    long countByPsProductIdAndPsStatusIn(Long productId, List<String> statuses);

    // ✅ Find all schedules for a given product id
    List<ProductionSchedule> findByPsProductId(Long productId);

    // ✅ Find schedules by product id and status
    List<ProductionSchedule> findByPsProductIdAndPsStatus(Long productId, String status);

    // ✅ Find schedules between start and end date (inclusive)
    List<ProductionSchedule> findByPsStartDateGreaterThanEqualAndPsEndDateLessThanEqual(
            LocalDate startDate,
            LocalDate endDate
    );

    // ✅ Find schedules by quantity
    List<ProductionSchedule> findByPsQuantity(Integer psQuantity);

    // ✅ Find schedules nearing deadline
    @Query("SELECT ps FROM ProductionSchedule ps WHERE ps.psEndDate <= :date")
    List<ProductionSchedule> findSchedulesByEndDate(@Param("date") LocalDate date);

    // ✅ Dynamic filter for reports
    @Query("SELECT ps FROM ProductionSchedule ps " +
           "WHERE (:status IS NULL OR ps.psStatus = :status) " +
           "AND (:productId IS NULL OR ps.psProductId = :productId) " +
           "AND (:startDate IS NULL OR ps.psStartDate >= :startDate) " +
           "AND (:endDate IS NULL OR ps.psEndDate <= :endDate)")
    List<ProductionSchedule> findForReport(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("status") String status,
            @Param("productId") Long productId
    );
}
