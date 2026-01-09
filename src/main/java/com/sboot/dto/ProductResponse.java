package com.sboot.dto;

public class ProductResponse {
    private Long productsId;
    private String productsName;
    private String productsDescription;
    private double productsUnitPrice;
    private int productsQuantity;
    private String productsImage;
    private String categoryName;
    private String supplierName;
	public ProductResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProductResponse(Long productsId, String productsName, String productsDescription, double productsUnitPrice,
			int productsQuantity, String productsImage, String categoryName, String supplierName) {
		super();
		this.productsId = productsId;
		this.productsName = productsName;
		this.productsDescription = productsDescription;
		this.productsUnitPrice = productsUnitPrice;
		this.productsQuantity = productsQuantity;
		this.productsImage = productsImage;
		this.categoryName = categoryName;
		this.supplierName = supplierName;
	}
	@Override
	public String toString() {
		return "ProductResponse [productsId=" + productsId + ", productsName=" + productsName + ", productsDescription="
				+ productsDescription + ", productsUnitPrice=" + productsUnitPrice + ", productsQuantity="
				+ productsQuantity + ", productsImage=" + productsImage + ", categoryName=" + categoryName
				+ ", supplierName=" + supplierName + "]";
	}
	public Long getProductsId() {
		return productsId;
	}
	public void setProductsId(Long productsId) {
		this.productsId = productsId;
	}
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
	public double getProductsUnitPrice() {
		return productsUnitPrice;
	}
	public void setProductsUnitPrice(double productsUnitPrice) {
		this.productsUnitPrice = productsUnitPrice;
	}
	public int getProductsQuantity() {
		return productsQuantity;
	}
	public void setProductsQuantity(int productsQuantity) {
		this.productsQuantity = productsQuantity;
	}
	public String getProductsImage() {
		return productsImage;
	}
	public void setProductsImage(String productsImage) {
		this.productsImage = productsImage;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

    // Constructor, Getters, Setters
}
