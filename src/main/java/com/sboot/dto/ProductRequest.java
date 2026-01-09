package com.sboot.dto;
 
public class ProductRequest {
    private String productsName;
    private String productsDescription;
    private Double productsUnitPrice;
    private Integer productsQuantity;
    private String productsImage;
    private Long productsCategoryId;
    private Long productsSupplierId;
    private Integer minThreshold;
    private Integer maxThreshold;
	public String getProductsName() {
		return productsName;
	}
	public void setProductsName(String productsName) {
		this.productsName = productsName;
	}
	public String getProductsDescription() {
		return productsDescription;
	}
	public void setProductsDescription(String productsDescription) {
		this.productsDescription = productsDescription;
	}
	public Double getProductsUnitPrice() {
		return productsUnitPrice;
	}
	public void setProductsUnitPrice(Double productsUnitPrice) {
		this.productsUnitPrice = productsUnitPrice;
	}
	public Integer getProductsQuantity() {
		return productsQuantity;
	}
	public void setProductsQuantity(Integer productsQuantity) {
		this.productsQuantity = productsQuantity;
	}
	public String getProductsImage() {
		return productsImage;
	}
	public void setProductsImage(String productsImage) {
		this.productsImage = productsImage;
	}
	public Long getProductsCategoryId() {
		return productsCategoryId;
	}
	public void setProductsCategoryId(Long productsCategoryId) {
		this.productsCategoryId = productsCategoryId;
	}
	public Long getProductsSupplierId() {
		return productsSupplierId;
	}
	public void setProductsSupplierId(Long productsSupplierId) {
		this.productsSupplierId = productsSupplierId;
	}
	public Integer getMinThreshold() {
		return minThreshold;
	}
	public void setMinThreshold(Integer minThreshold) {
		this.minThreshold = minThreshold;
	}
	public Integer getMaxThreshold() {
		return maxThreshold;
	}
	public void setMaxThreshold(Integer maxThreshold) {
		this.maxThreshold = maxThreshold;
	}
	public ProductRequest(String productsName, String productsDescription, Double productsUnitPrice,
			Integer productsQuantity, String productsImage, Long productsCategoryId, Long productsSupplierId,
			Integer minThreshold, Integer maxThreshold) {
		super();
		this.productsName = productsName;
		this.productsDescription = productsDescription;
		this.productsUnitPrice = productsUnitPrice;
		this.productsQuantity = productsQuantity;
		this.productsImage = productsImage;
		this.productsCategoryId = productsCategoryId;
		this.productsSupplierId = productsSupplierId;
		this.minThreshold = minThreshold;
		this.maxThreshold = maxThreshold;
	}
    
    
	
    // Getters and Setters
}
 
 