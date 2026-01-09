// ProductService.java
package com.sboot.service;
 
import com.sboot.dto.ProductRequest;
import com.sboot.dto.ProductResponse;
import com.sboot.entity.Category;
import com.sboot.entity.Product;
import com.sboot.entity.Supplier;
import com.sboot.repository.CategoryRepository;
import com.sboot.repository.ProductRepository;
import com.sboot.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.stream.Collectors;
 
@Service
public class ProductService {
 
    @Autowired private ProductRepository productRepository;
    @Autowired private SupplierRepository supplierRepository;
    @Autowired private CategoryRepository categoryRepository;
 
    public Product createProduct(ProductRequest request) {
        Supplier supplier = supplierRepository.findById(request.getProductsSupplierId())
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));
 
        Category category = categoryRepository.findById(request.getProductsCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
 
        Product product = new Product();
        product.setProductsName(request.getProductsName());
        product.setProductsDescription(request.getProductsDescription());
        product.setProductsUnitPrice(request.getProductsUnitPrice());
        product.setProductsQuantity(request.getProductsQuantity());
        product.setProductsImage(request.getProductsImage());
        product.setSupplier(supplier);
        product.setCategory(category);
        product.setMinThreshold(request.getMinThreshold());
        product.setMaxThreshold(request.getMaxThreshold());
 
        return productRepository.save(product);
    }
 
    public Product updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
 
        product.setProductsName(request.getProductsName());
        product.setProductsDescription(request.getProductsDescription());
        product.setProductsUnitPrice(request.getProductsUnitPrice());
        product.setProductsQuantity(request.getProductsQuantity());
        product.setProductsImage(request.getProductsImage());
        product.setMinThreshold(request.getMinThreshold());
        product.setMaxThreshold(request.getMaxThreshold());
 
        Category category = categoryRepository.findById(request.getProductsCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        product.setCategory(category);
 
        Supplier supplier = supplierRepository.findById(request.getProductsSupplierId())
                .orElseThrow(() -> new IllegalArgumentException("Supplier not found"));
        product.setSupplier(supplier);
 
        return productRepository.save(product);
    }
 
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
 
    public List<ProductResponse> getAllProductsDto() {
        return productRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }
 
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        return toDTO(product);
    }
 
    public List<ProductResponse> getProductsByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        return productRepository.findByCategory(category).stream().map(this::toDTO).collect(Collectors.toList());
    }
 
    private ProductResponse toDTO(Product product) {
        ProductResponse dto = new ProductResponse();
        dto.setProductsId(product.getProductsId());
        dto.setProductsName(product.getProductsName());
        dto.setProductsDescription(product.getProductsDescription());
        dto.setProductsUnitPrice(product.getProductsUnitPrice());
        dto.setProductsQuantity(product.getProductsQuantity());
        dto.setProductsImage(product.getProductsImage());
        dto.setCategoryName(product.getCategory().getCategoryName());
        dto.setSupplierName(product.getSupplier().getSuppliersName());
        return dto;
    }
}
 
 
 