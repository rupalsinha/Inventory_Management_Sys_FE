package com.sboot.entity;
 
import java.time.LocalDate;
 
import jakarta.persistence.Column;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.SequenceGenerator;

import jakarta.persistence.Table;
 
@Entity
@Table(name = "RETURN_ORDERS")
public class ReturnOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "return_order_seq")
	@SequenceGenerator(name = "return_order_seq", sequenceName = "RETURN_ORDER_SEQ", allocationSize = 1)
	@Column(name = "ROID")
	private Long roId;

	@Column(name = "ROPURCHASEORDERID")
    private Long roPurchaseOrderId;

	@Column(name = "RORETURNEDBY")
    private String roReturnedBy;

	@Column(name = "RORETURNDATE")
    private LocalDate roReturnDate;

	@Column(name = "RORETURNREASON")
    private String roReturnReason;

	@Column(name = "ROSTATUS")
    private String roStatus;

	
	public ReturnOrder() {

		super();

		// TODO Auto-generated constructor stub

	}

	public ReturnOrder(Long roId, Long roPurchaseOrderId, String roReturnedBy, LocalDate roReturnDate,

			String roReturnReason, String roStatus) {

		super();

		this.roId = roId;

		this.roPurchaseOrderId = roPurchaseOrderId;

		this.roReturnedBy = roReturnedBy;

		this.roReturnDate = roReturnDate;

		this.roReturnReason = roReturnReason;

		this.roStatus = roStatus;

	}

	public Long getRoId() {

		return roId;

	}

	public void setRoId(Long roId) {

		this.roId = roId;

	}

	public Long getRoPurchaseOrderId() {

		return roPurchaseOrderId;

	}

	public void setRoPurchaseOrderId(Long roPurchaseOrderId) {

		this.roPurchaseOrderId = roPurchaseOrderId;

	}

	public String getRoReturnedBy() {

		return roReturnedBy;

	}

	public void setRoReturnedBy(String roReturnedBy) {

		this.roReturnedBy = roReturnedBy;

	}

	public LocalDate getRoReturnDate() {

		return roReturnDate;

	}

	public void setRoReturnDate(LocalDate roReturnDate) {

		this.roReturnDate = roReturnDate;

	}

	public String getRoReturnReason() {

		return roReturnReason;

	}

	public void setRoReturnReason(String roReturnReason) {

		this.roReturnReason = roReturnReason;

	}

	public String getRoStatus() {

		return roStatus;

	}

	public void setRoStatus(String roStatus) {

		this.roStatus = roStatus;

	}


}
 
    
 
 
 