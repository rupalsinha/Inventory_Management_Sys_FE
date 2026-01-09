package com.sboot.dto;


import java.util.List;

import com.sboot.entity.ReturnOrder;
import com.sboot.entity.ReturnOrderItem;
 
 
public class ReturnRequestDto {

    private ReturnOrder returnOrder;

    private List<ReturnOrderItem> items;

	public ReturnRequestDto() {

		super();

		// TODO Auto-generated constructor stub

	}

	public ReturnRequestDto(ReturnOrder returnOrder, List<ReturnOrderItem> items) {

		super();

		this.returnOrder = returnOrder;

		this.items = items;

	}

	public ReturnOrder getReturnOrder() {

		return returnOrder;

	}

	public void setReturnOrder(ReturnOrder returnOrder) {

		this.returnOrder = returnOrder;

	}

	public List<ReturnOrderItem> getItems() {

		return items;

	}

	public void setItems(List<ReturnOrderItem> items) {

		this.items = items;

	}
 
}
 
 
