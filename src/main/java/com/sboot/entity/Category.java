package com.sboot.entity;
 
import jakarta.persistence.*;
import java.util.*;
 
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
 
@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "CATEGORIES")
public class Category {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "category_seq")
    @SequenceGenerator(name = "category_seq", sequenceName = "CATEGORY_SEQ", allocationSize = 1)
	@Column(name = "CATEGORIESID")
    private Long categoriesId;
	@Column(name = "CATEGORYNAME")
    private String categoryName;
 
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
   // @JsonManagedReference
    @JsonIgnore
    private List<Product> products;
 
	public Category() {
		super();
		// TODO Auto-generated constructor stub
	}
 
	public Category(Long categoriesId, String categoryName, List<Product> products) {
		super();
		this.categoriesId = categoriesId;
		this.categoryName = categoryName;
		this.products = products;
	}
 
	@Override
	public String toString() {
		return "Category [categoriesId=" + categoriesId + ", categoryName=" + categoryName + ", products=" + products
				+ "]";
	}
 
	public Long getCategoriesId() {
		return categoriesId;
	}
 
	public void setCategoriesId(Long categoriesId) {
		this.categoriesId = categoriesId;
	}
 
	public String getCategoryName() {
		return categoryName;
	}
 
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
 
	public List<Product> getProducts() {
		return products;
	}
 
	public void setProducts(List<Product> products) {
		this.products = products;
	}
 
    // Getters and Setters
}
 
 







