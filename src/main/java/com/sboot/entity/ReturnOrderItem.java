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

@Table(name = "RETURN_ORDER_ITEMS")

public class ReturnOrderItem {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "return_order_item_seq")
	@SequenceGenerator(name = "return_order_item_seq", sequenceName = "RETURN_ORDER_ITEM_SEQ", allocationSize = 1)
	@Column(name = "ROIID")
    private Long roiId;

	@Column(name = "ROIRETURNORDERID")
    private Long roiReturnOrderId;

	@Column(name = "ROIPRODUCTID")
    private Long roiProductId;

	@Column(name = "ROIQUANTITY")
    private Integer roiQuantity;

	@Column(name = "ROICONDITIONNOTE")
    private String roiConditionNote;

	public ReturnOrderItem() {

		super();

		// TODO Auto-generated constructor stub

	}

	public ReturnOrderItem(Long roiId, Long roiReturnOrderId, Long roiProductId, Integer roiQuantity,

			String roiConditionNote) {

		super();

		this.roiId = roiId;

		this.roiReturnOrderId = roiReturnOrderId;

		this.roiProductId = roiProductId;

		this.roiQuantity = roiQuantity;

		this.roiConditionNote = roiConditionNote;

	}

	public Long getRoiId() {

		return roiId;

	}

	public void setRoiId(Long roiId) {

		this.roiId = roiId;

	}

	public Long getRoiReturnOrderId() {

		return roiReturnOrderId;

	}

	public void setRoiReturnOrderId(Long roiReturnOrderId) {

		this.roiReturnOrderId = roiReturnOrderId;

	}

	public Long getRoiProductId() {

		return roiProductId;

	}

	public void setRoiProductId(Long roiProductId) {

		this.roiProductId = roiProductId;

	}

	public Integer getRoiQuantity() {

		return roiQuantity;

	}

	public void setRoiQuantity(Integer roiQuantity) {

		this.roiQuantity = roiQuantity;

	}

	public String getRoiConditionNote() {

		return roiConditionNote;

	}

	public void setRoiConditionNote(String roiConditionNote) {

		this.roiConditionNote = roiConditionNote;

	}
 
    

}
 
 
