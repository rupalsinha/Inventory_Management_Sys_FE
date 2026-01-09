package com.sboot.entity;

import jakarta.persistence.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "PURCHASE_ORDER_ITEMS")
public class PurchaseOrderItem {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "poi_seq")
    @SequenceGenerator(name = "poi_seq", sequenceName = "POI_SEQ", allocationSize = 1)
	@Column(name = "POIID")
    private Long poiId;

    @ManyToOne
    @JoinColumn(name = "POIPURCHASEORDERID")
    @JsonBackReference
    private PurchaseOrder purchaseOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "POIPRODUCTID", referencedColumnName = "PRODUCTSID")
    private Product product;


    @Column(name = "POIQUANTITY")
    private Integer poiQuantity;
    
    @Column(name = "POICOST")
    private Double poiCost;
    
	public PurchaseOrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public PurchaseOrderItem(Long poiId, PurchaseOrder purchaseOrder, Product product, Integer poiQuantity,
			Double poiCost) {
		super();
		this.poiId = poiId;
		this.purchaseOrder = purchaseOrder;
		this.product = product;
		this.poiQuantity = poiQuantity;
		this.poiCost = poiCost;
	}
	@Override
	public String toString() {
		return "PurchaseOrderItem [poiId=" + poiId + ", purchaseOrder=" + purchaseOrder + ", product=" + product
				+ ", poiQuantity=" + poiQuantity + ", poiCost=" + poiCost + "]";
	}
	public Long getPoiId() {
		return poiId;
	}
	public void setPoiId(Long poiId) {
		this.poiId = poiId;
	}
	public PurchaseOrder getPurchaseOrder() {
		return purchaseOrder;
	}
	public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
		this.purchaseOrder = purchaseOrder;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public Integer getPoiQuantity() {
		return poiQuantity;
	}
	public void setPoiQuantity(Integer poiQuantity) {
		this.poiQuantity = poiQuantity;
	}
	public Double getPoiCost() {
		return poiCost;
	}
	public void setPoiCost(Double poiCost) {
		this.poiCost = poiCost;
	}

    // Getters and Setters
}