package com.sboot.repository;
 
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sboot.entity.Product;
import com.sboot.entity.RawMaterial;

import jakarta.persistence.LockModeType;
 
@Repository

public interface RawMaterialsRepository extends JpaRepository<RawMaterial, Long> {
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select r from RawMaterial r where r.product.productsId = :productId")
	List<RawMaterial> findByProductForUpdate(@Param("productId") Long productId);
	 List<RawMaterial> findByProduct(Product product);
}

 