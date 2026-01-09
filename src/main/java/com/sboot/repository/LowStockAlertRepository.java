//package com.sboot.repository;
//
//import com.sboot.entity.ProductionSchedule;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.List;
//
//public interface LowStockAlertRepository extends JpaRepository<ProductionSchedule, Long> {
//
//    // ✅ Fetch all active schedules (CREATED or IN_PROGRESS) for a given product
//    @Query("SELECT ps FROM ProductionSchedule ps " +
//           "WHERE ps.psProductId = :productId " +
//           "AND ps.psStatus IN ('CREATED', 'IN_PROGRESS')")
//    List<ProductionSchedule> findActiveSchedules(@Param("productId") Long productId);
//
//    // Optional: get all schedules by status
//    List<ProductionSchedule> findByPsStatus(String status);
//
//    // Optional: get all schedules for a product
//    List<ProductionSchedule> findByPsProductId(Long productId);
//}

/*package com.sboot.repository;

import com.sboot.entity.LowStockAlert;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LowStockAlertRepository extends JpaRepository<LowStockAlert, Long> {

<<<<<<< HEAD
=======
    // Check if alert already exists for a product with a specific status
>>>>>>> aabc32e38934a1370f2c6662f3fa59848e3c6b83
	@Query("SELECT CASE WHEN COUNT(l) > 0 THEN TRUE ELSE FALSE END " +
	           "FROM LowStockAlert l WHERE l.productId = :productId AND l.status = :status")
	    boolean existsByProductIdAndStatus(@Param("productId") Long productId,
	                                       @Param("status") String status);
<<<<<<< HEAD

=======
	
	
	boolean existsByProductIdAndStatus(Long productId, String status);
	
>>>>>>> aabc32e38934a1370f2c6662f3fa59848e3c6b83
    // Get all alerts for a product
    List<LowStockAlert> findByProductId(Long productId);

    // Get alerts by status
    List<LowStockAlert> findByStatus(String status);
    Page<LowStockAlert> findByProductIdAndStatus(Long productId, String status, Pageable pageable);
    
    @Query("SELECT l.id FROM LowStockAlert l WHERE l.productId = :productId AND l.status = :status")
    List<Long> findByProductIdAndStatusLimited(
            @Param("productId") Long productId,
            @Param("status") String status,
            Pageable pageable);
}*/

package com.sboot.repository;

import com.sboot.entity.LowStockAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LowStockAlertRepository extends JpaRepository<LowStockAlert, Long> {

    boolean existsByProductIdAndStatus(Long productId, String status);

    List<LowStockAlert> findByProductId(Long productId);

    List<LowStockAlert> findByStatus(String status);

    // Oracle 11g-compatible method to get first N alerts
    @Query(value = "SELECT * FROM low_stock_alerts l " +
                   "WHERE l.product_id = :productId AND l.status = :status " +
                   "AND ROWNUM <= :limit", nativeQuery = true)
    List<LowStockAlert> findLimitedByProductIdAndStatus(
            @Param("productId") Long productId,
            @Param("status") String status,
            @Param("limit") int limit
    );
}


