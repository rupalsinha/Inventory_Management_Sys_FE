package com.sboot.controller;
 
import com.sboot.dto.ProductRequest;

import com.sboot.dto.ProductResponse;

import com.sboot.entity.Product;

import com.sboot.service.ProductService;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
 
@RestController

@RequestMapping("/api/products")

public class ProductController {
 
    @Autowired private ProductService productService;
 
    @PostMapping

    public ResponseEntity<Product> createProduct(@RequestBody ProductRequest request) {

        Product createdProduct = productService.createProduct(request);

        return ResponseEntity.ok(createdProduct);

    }

    @PutMapping("/{id}")

    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody ProductRequest request) {

        return ResponseEntity.ok(productService.updateProduct(id, request));

    }
 
    @DeleteMapping("/{id}")

    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();

    }


    @GetMapping

    public ResponseEntity<List<ProductResponse>> getAllProducts() {

        return ResponseEntity.ok(productService.getAllProductsDto());

    }

    @GetMapping("/{id}")

    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {

        return ResponseEntity.ok(productService.getProductById(id));

    }
 
    @GetMapping("/category/{categoryId}")

    public ResponseEntity<List<ProductResponse>> getProductsByCategory(@PathVariable Long categoryId) {

        return ResponseEntity.ok(productService.getProductsByCategory(categoryId));

    }
 
}

 