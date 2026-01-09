package com.sboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="PRODUCTION_LINE")
public class ProductionLine {

	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "line_seq")
    @SequenceGenerator(name = "line_seq", sequenceName = "LINE_SEQ", allocationSize = 1)
	@Column(name = "LINEID")
	private Long lineId;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID", nullable = false)
	private ProductionUnit productionUnit;
	
	@Column(name = "LINENAME")
	private String lineName;
	
	@Column(name = "CAPACITY")
	private Long capacity;
	
	@Column(name = "STATUS")
	private String status;

	public ProductionLine() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ProductionLine(Long lineId, ProductionUnit productionUnit, String lineName, Long capacity, String status) {
		super();
		this.lineId = lineId;
		this.productionUnit = productionUnit;
		this.lineName = lineName;
		this.capacity = capacity;
		this.status = status;
	}

	public Long getLineId() {
		return lineId;
	}

	public void setLineId(Long lineId) {
		this.lineId = lineId;
	}

	public ProductionUnit getProductionUnit() {
		return productionUnit;
	}

	public void setProductionUnit(ProductionUnit productionUnit) {
		this.productionUnit = productionUnit;
	}

	public String getLineName() {
		return lineName;
	}

	public void setLineName(String lineName) {
		this.lineName = lineName;
	}

	public Long getCapacity() {
		return capacity;
	}

	public void setCapacity(Long capacity) {
		this.capacity = capacity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
	
	
}
