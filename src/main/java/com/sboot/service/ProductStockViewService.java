package com.sboot.service;
import com.sboot.dto.ProductStockView;
import com.sboot.entity.Product;
import com.sboot.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductStockViewService {

	@Autowired
    private final ProductRepository productRepository;

    public ProductStockViewService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductStockView> getAllProductStockViews() {
        List<Product> products = productRepository.findAll();

        return products.stream().map(product -> {
            String alert = "Normal";

            if (product.getProductsQuantity() < product.getMinThreshold()) {
                alert = "Below Minimum Threshold";
            } else if (product.getProductsQuantity() > product.getMaxThreshold()) {
                alert = "Above Maximum Threshold";
            }

            return new ProductStockView(
                    product.getProductsId(),
                    product.getProductsName(),
                    product.getProductsQuantity(),
                    product.getMinThreshold(),
                    product.getMaxThreshold(),                    
                    alert,
                    product.getCategory().getCategoryName()
            );
        }).collect(Collectors.toList());
    }

    public ProductStockView getProductStockViewById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        String alert = "Normal";

        if (product.getProductsQuantity() < product.getMinThreshold()) {
            alert = "Below Minimum Threshold";
        } else if (product.getProductsQuantity() > product.getMaxThreshold()) {
            alert = "Above Maximum Threshold";
        }

        return new ProductStockView(
                product.getProductsId(),
                product.getProductsName(),
                product.getProductsQuantity(),
                product.getMinThreshold(),
                product.getMaxThreshold(),
                alert,
                product.getCategory().getCategoryName()
        );
    }
}
