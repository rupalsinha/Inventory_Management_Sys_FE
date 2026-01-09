package com.sboot.entity;

import jakarta.persistence.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "SUPPLIERS")
public class Supplier {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "supplier_seq")
	@SequenceGenerator(name = "supplier_seq", sequenceName = "SUPPLIER_SEQ", allocationSize = 1)
	@Column(name = "SUPPLIERSID")
	private Long suppliersId;
	
	@Column(name = "SUPPLIERSNAME")
    private String suppliersName;
	
	@Column(name = "SUPPLIERSPHONE")
    private String suppliersPhone;
	
	@Column(name = "SUPPLIERSEMAIL")
    private String suppliersEmail;
	
	@Column(name = "SUPPLIERSCONTACTPERSON")
    private String suppliersContactPerson;

    @ManyToOne
    @JoinColumn(name = "SUPPLIERSADDRESSID")
    
    private Address address;

    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Product> products;

	public Supplier() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Supplier(Long suppliersId, String suppliersName, String suppliersPhone, String suppliersEmail,
			String suppliersContactPerson, Address address, List<Product> products) {
		super();
		this.suppliersId = suppliersId;
		this.suppliersName = suppliersName;
		this.suppliersPhone = suppliersPhone;
		this.suppliersEmail = suppliersEmail;
		this.suppliersContactPerson = suppliersContactPerson;
		this.address = address;
		this.products = products;
	}

	@Override
	public String toString() {
		return "Supplier [suppliersId=" + suppliersId + ", suppliersName=" + suppliersName + ", suppliersPhone="
				+ suppliersPhone + ", suppliersEmail=" + suppliersEmail + ", suppliersContactPerson="
				+ suppliersContactPerson + ", address=" + address + ", products=" + products + "]";
	}

	public Long getSuppliersId() {
		return suppliersId;
	}

	public void setSuppliersId(Long suppliersId) {
		this.suppliersId = suppliersId;
	}

	public String getSuppliersName() {
		return suppliersName;
	}

	public void setSuppliersName(String suppliersName) {
		this.suppliersName = suppliersName;
	}

	public String getSuppliersPhone() {
		return suppliersPhone;
	}

	public void setSuppliersPhone(String suppliersPhone) {
		this.suppliersPhone = suppliersPhone;
	}

	public String getSuppliersEmail() {
		return suppliersEmail;
	}

	public void setSuppliersEmail(String suppliersEmail) {
		this.suppliersEmail = suppliersEmail;
	}

	public String getSuppliersContactPerson() {
		return suppliersContactPerson;
	}

	public void setSuppliersContactPerson(String suppliersContactPerson) {
		this.suppliersContactPerson = suppliersContactPerson;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

    // Getters and Setters
}
