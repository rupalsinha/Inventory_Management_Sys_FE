package com.sboot.service;
 
import com.sboot.dto.InventoryReportFilterDTO;

import com.sboot.dto.StockReportDTO;

import com.sboot.dto.InventoryTransactionReportDTO;

import com.sboot.dto.InventorySummaryDTO;

import com.sboot.entity.InventoryTransaction;

import com.sboot.entity.Product;

import com.sboot.repository.InventoryTransactionRepository;

import com.sboot.repository.ProductRepository;

import org.springframework.stereotype.Service;
 
import java.time.LocalDateTime;

import java.time.LocalTime;

import java.time.ZoneId;

import java.util.List;

import java.util.Optional;

import java.util.stream.Collectors;
 
@Service

public class InventoryReportService {
 
    private final ProductRepository productRepository;

    private final InventoryTransactionRepository transactionRepository;
 
    public InventoryReportService(ProductRepository productRepository,

                                  InventoryTransactionRepository transactionRepository) {

        this.productRepository = productRepository;

        this.transactionRepository = transactionRepository;

    }
 
    /** 

     * Generate Stock Level Report with optional category filter

     */

    public List<StockReportDTO> getStockReport(InventoryReportFilterDTO filter) {

        List<Product> products = (List<Product>) productRepository.findAll();
 
        return products.stream()

                // Filter by category if provided

                .filter(p -> filter.getCategoryId() == null ||

                             (p.getCategory() != null &&

                              p.getCategory().getCategoriesId().equals(filter.getCategoryId())))

                .map(this::mapToStockReportDTO)

                .collect(Collectors.toList());

    }
 
    /**

     * Generate Inventory Transaction Report (no filters)

     */

    public List<InventoryTransactionReportDTO> getTransactionReport() {

        List<InventoryTransaction> transactions = transactionRepository.findAll();
 
        return transactions.stream()

                .map(this::mapToTransactionReportDTO)

                .collect(Collectors.toList());

    }
 
    /**

     * Generate Inventory Transaction Report (with filters)

     */

    public List<InventoryTransactionReportDTO> getTransactionReport(InventoryReportFilterDTO filter) {

        List<InventoryTransaction> transactions = transactionRepository.findAll();
 
        return transactions.stream()

                // Filter by category

                .filter(t -> {

                    if (filter.getCategoryId() == null) {

                        return true; // no filter, keep all

                    }

                    if (t.getItProductId() == null) {

                        return false;

                    }

                    Optional<Product> prodOpt = productRepository.findById(t.getItProductId());

                    return prodOpt.isPresent() &&

                           prodOpt.get().getCategory() != null &&

                           prodOpt.get().getCategory().getCategoriesId().equals(filter.getCategoryId());

                })

                // Filter by date range

                .filter(t -> {

                    if (filter.getStartDate() == null && filter.getEndDate() == null) return true;
 
                    LocalDateTime txDate = LocalDateTime.ofInstant(

                            t.getItTransactionDate().toInstant(),

                            ZoneId.systemDefault()

                    );
 
                    boolean afterStart = filter.getStartDate() == null || !txDate.isBefore(filter.getStartDate().atStartOfDay());

                    boolean beforeEnd = filter.getEndDate() == null || !txDate.isAfter(filter.getEndDate().atTime(LocalTime.MAX));
 
                    return afterStart && beforeEnd;

                })

                // Map to DTO

                .map(this::mapToTransactionReportDTO)

                .collect(Collectors.toList());
 
    }
 
    /** Mapping helpers */

    private StockReportDTO mapToStockReportDTO(Product p) {

        StockReportDTO dto = new StockReportDTO();

        dto.setProductId(p.getProductsId());

        dto.setProductName(p.getProductsName());

        dto.setProductDescription(p.getProductsDescription());

        dto.setCategoryName(p.getCategory() != null ? p.getCategory().getCategoryName() : null);

        dto.setUnitPrice(p.getProductsUnitPrice() != null ? p.getProductsUnitPrice().floatValue() : null);

        dto.setQuantity(p.getProductsQuantity());

        dto.setMinThreshold(p.getMinThreshold());

        dto.setMaxThreshold(p.getMaxThreshold());

        return dto;

    }
 
    private InventoryTransactionReportDTO mapToTransactionReportDTO(InventoryTransaction t) {

        InventoryTransactionReportDTO dto = new InventoryTransactionReportDTO();

        dto.setTransactionId(t.getItId());
 
        // Fetch product details

        if (t.getItProductId() != null) {

            Optional<Product> productOpt = productRepository.findById(t.getItProductId());

            productOpt.ifPresent(product -> {

                dto.setProductId(product.getProductsId());

                dto.setProductName(product.getProductsName());

            });

        }
 
        dto.setQuantity(t.getItQuantity());

        dto.setTransactionType(t.getItTransactionType());
 
        if (t.getItTransactionDate() != null) {

            dto.setTransactionDate(

                LocalDateTime.ofInstant(t.getItTransactionDate().toInstant(), ZoneId.systemDefault())

            );

        } else {

            dto.setTransactionDate(null);

        }
 
        return dto;

    }

}

 