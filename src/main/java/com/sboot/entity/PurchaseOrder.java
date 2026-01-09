package com.sboot.entity;
 
import jakarta.persistence.*;
 
import java.time.LocalDate;

import java.time.LocalDateTime;

import java.util.Date;

import java.util.List;
 
@Entity

@Table(name = "PURCHASE_ORDERS")

public class PurchaseOrder {


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "purchase_order_seq")
    @SequenceGenerator(name = "purchase_order_seq", sequenceName = "PURCHASE_ORDER_SEQ", allocationSize = 1)
    @Column(name = "POID")
    private Long poId;

    @Column(name = "POORDERDATE")
    private LocalDateTime poOrderDate;

    @Column(name = "POEXPECTEDDELIVERY_DATE")
    private LocalDate poExpectedDelivery_date;

    @Column(name = "PODELIVERYSTATUS")
    private String poDeliveryStatus;
    
    @Column(name = "POACTUALDELIVERY_DATE")
    private LocalDate poActualDeliveryDate;
 
    @ManyToOne
    @JoinColumn(name = "POSUPPLIERID", referencedColumnName = "SUPPLIERSID")
    private Supplier supplier;
 
    @ManyToOne
    @JoinColumn(name = "POUSERID", referencedColumnName = "USERID")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
 


    public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	@OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)

    private List<PurchaseOrderItem> items;
 
 
	public LocalDate getPoActualDeliveryDate() {
		return poActualDeliveryDate;
	}

	public void setPoActualDeliveryDate(LocalDate poActualDeliveryDate) {
		this.poActualDeliveryDate = poActualDeliveryDate;
	}

	public List<PurchaseOrderItem> getItems() {

		return items;

	}
 
	public void setItems(List<PurchaseOrderItem> items) {

		this.items = items;

	}
 
	public Long getPoId() {

		return poId;

	}
 
	public void setPoId(Long poId) {

		this.poId = poId;

	}
 
	public LocalDateTime getPoOrderDate() {

		return poOrderDate;

	}
 
	public void setPoOrderDate(LocalDateTime poOrderDate) {

		this.poOrderDate = poOrderDate;

	}
 
	

	public LocalDate getPoExpectedDelivery_date() {

		return poExpectedDelivery_date;

	}
 
	public void setPoExpectedDelivery_date(LocalDate localDate) {

		this.poExpectedDelivery_date = localDate;

	}
 
	public String getPoDeliveryStatus() {

		return poDeliveryStatus;

	}
 
	public void setPoDeliveryStatus(String poDeliveryStatus) {

		this.poDeliveryStatus = poDeliveryStatus;

	}
 
	public Supplier getSupplier() {

		return supplier;

	}
 
	public void setSupplier(Supplier supplier) {

		this.supplier = supplier;

	}
 
	public User getUser() {

		return user;

	}
 
	public void setUser(User user) {

		this.user = user;

	}
	
	

	@Override
	public String toString() {
		return "PurchaseOrder [poId=" + poId + ", poOrderDate=" + poOrderDate + ", poExpectedDelivery_date="
				+ poExpectedDelivery_date + ", poDeliveryStatus=" + poDeliveryStatus + ", supplier=" + supplier
				+ ", user=" + user + ", items=" + items + "]";
	}

	public PurchaseOrder(Long poId, LocalDateTime poOrderDate, LocalDate poExpectedDelivery_date,
			String poDeliveryStatus, Supplier supplier, User user, List<PurchaseOrderItem> items) {
		super();
		this.poId = poId;
		this.poOrderDate = poOrderDate;
		this.poExpectedDelivery_date = poExpectedDelivery_date;
		this.poDeliveryStatus = poDeliveryStatus;
		this.supplier = supplier;
		this.user = user;
		this.items = items;
	}

	
	public PurchaseOrder() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PurchaseOrder(long l, String string, LocalDate now, LocalDate plusDays, Object object) {
		// TODO Auto-generated constructor stub
	}	

}

 