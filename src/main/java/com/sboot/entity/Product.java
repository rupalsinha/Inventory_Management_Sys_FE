package com.sboot.entity;

import jakarta.persistence.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "PRODUCTS")
public class Product {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(name = "product_seq", sequenceName = "PRODUCT_SEQ", allocationSize = 1)
	@Column(name = "PRODUCTSID")
    private Long productsId;
	
	@Column(name = "PRODUCTSNAME")
    private String productsName;
	
	@Column(name = "PRODUCTSDESCRIPTION")
	private String productsDescription;
	
	@Column(name = "PRODUCTSUNITPRICE")
    private Double productsUnitPrice;
	
	@Column(name = "PRODUCTSQUANTITY")
    private Integer productsQuantity;
	
	@Column(name = "PRODUCTSIMAGE")
    private String productsImage;

    @ManyToOne
    @JoinColumn(name = "PRODUCTSCATEGORYID")
    @JsonBackReference
    private Category category;

    @ManyToOne
    @JoinColumn(name = "PRODUCTSSUPPLIERID")
    private Supplier supplier;
    
    // New fields for inventory threshold tracking
    @Column(nullable = false)
    private Integer minThreshold;

    @Column(nullable = false)
    private Integer maxThreshold;

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product(Long productsId, String productsName, String productsDescription, Double productsUnitPrice,
			Integer productsQuantity, String productsImage, Category category, Supplier supplier, int maxThreshold, int minThreshold) {
		super();
		this.productsId = productsId;
		this.productsName = productsName;
		this.productsDescription = productsDescription;
		this.productsUnitPrice = productsUnitPrice;
		this.productsQuantity = productsQuantity;
		this.productsImage = productsImage;
		this.category = category;
		this.supplier = supplier;
		this.maxThreshold= maxThreshold;
		this.minThreshold= minThreshold;
	}

	@Override
	public String toString() {
		return "Product [productsId=" + productsId + ", productsName=" + productsName + ", productsDescription="
				+ productsDescription + ", productsUnitPrice=" + productsUnitPrice + ", productsQuantity="
				+ productsQuantity + ", productsImage=" + productsImage + ", category=" + category + ", supplier="
				+ supplier + "]";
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

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public Supplier getSupplier() {
		return supplier;
	}

	public void setSupplier(Supplier supplier) {
		this.supplier = supplier;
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

	public void setProductName(String string) {
		// TODO Auto-generated method stub
		
	}

    // Getters and Setters
}