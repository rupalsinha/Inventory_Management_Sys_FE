package com.sboot.service;

import com.sboot.repository.ProductRepository;
import com.sboot.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class InventoryDashboardService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public InventoryDashboardService(ProductRepository productRepository,
                                     CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public Map<String, Long> getInventoryStats() {
        Map<String, Long> stats = new HashMap<>();

        stats.put("totalProductsInStock", productRepository.getTotalProductsInStock());
        stats.put("lowStockItems", productRepository.getLowStockCount());
        stats.put("outOfStockItems", productRepository.getOutOfStockCount());
        stats.put("totalCategories", categoryRepository.countBy());

        return stats;
    }
}
