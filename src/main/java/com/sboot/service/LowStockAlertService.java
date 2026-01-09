package com.sboot.service;
import org.springframework.data.domain.PageRequest;

 
 
import com.sboot.entity.LowStockAlert;
import com.sboot.repository.LowStockAlertRepository;
import com.sboot.repository.ProductRepository;
import com.sboot.entity.Product;

import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
@Service
public class LowStockAlertService {
    private static final Logger logger = LoggerFactory.getLogger(LowStockAlertService.class);
 
    private final LowStockAlertRepository alertRepo;
    private final ProductRepository productRepo;
 
    public LowStockAlertService(LowStockAlertRepository alertRepo, ProductRepository productRepo) {
        this.alertRepo = alertRepo;
        this.productRepo = productRepo;
    }
 
    @Scheduled(cron = "*/10 * * * * *") // every 10 seconds
    public void autoCheckStockLevels() {
        logger.info("Running scheduled stock check...");
        checkAndGenerateAlerts();
    }
 

    
    public void checkAndGenerateAlerts() {
        List<Product> products = productRepo.findAll();
        for (Product product : products) {
            if (product.getProductsQuantity() < product.getMinThreshold()) {
                // Check if any alert exists using Oracle 11g-compatible method
                boolean exists = !alertRepo
                        .findLimitedByProductIdAndStatus(product.getProductsId(), "ACKNOWLEDGED", 1)
                        .isEmpty();

                if (!exists) {
                    LowStockAlert alert = new LowStockAlert();
                    alert.setProductId(product.getProductsId());
                    alert.setProductName(product.getProductsName());
                    alert.setCurrentStock(product.getProductsQuantity());
                    alert.setThreshold(product.getMinThreshold());
                    alert.setStatus("NEW");
                    alert.setCreatedAt(Instant.now());
                    alertRepo.save(alert);
                    logger.warn("Low stock alert created for product: {}", product.getProductsName());
                }
            }
        }
    }
 
    public List<LowStockAlert> getAllAlerts() {
        return alertRepo.findAll();
    }
 
    public LowStockAlert acknowledgeAlert(Long id) {
        LowStockAlert alert = alertRepo.findById(id).orElseThrow();
        alert.setStatus("ACKNOWLEDGED");
        return alertRepo.save(alert);
    }
}
 