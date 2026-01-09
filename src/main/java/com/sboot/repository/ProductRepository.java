package com.sboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sboot.entity.Category;
import com.sboot.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
	
	@Query("SELECT p FROM Product p WHERE LOWER(p.productsName) LIKE LOWER(CONCAT('%', :name, '%'))")
	List<Product> searchByName(@Param("name") String name);
 
    // If you want search by exact id
    List<Product> findByProductsId(Long id);
    
    List<Product> findByCategory(Category category);
 
    List<Product> searchByProductsNameContainingIgnoreCase(String name);
    
    @Query("SELECT p FROM Product p WHERE p.productsQuantity < p.minThreshold")
    List<Product> findLowStockProducts();
    
    @Query("SELECT COALESCE(SUM(p.productsQuantity), 0) FROM Product p")
    Long getTotalProductsInStock();

    // Low stock items (below threshold)
    @Query("SELECT COUNT(p) FROM Product p WHERE p.productsQuantity < p.minThreshold")
    Long getLowStockCount();

    // Out-of-stock items
    @Query("SELECT COUNT(p) FROM Product p WHERE p.productsQuantity = 0")
    Long getOutOfStockCount();
    
    Optional<Product> findByProductsNameIgnoreCase(String productsName);
 
}
