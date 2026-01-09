package com.sboot.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;


@Entity
@Table(name = "PRODUCTION_UNIT")
public class ProductionUnit {

	
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "unit_seq")
    @SequenceGenerator(name = "unit_seq", sequenceName = "UNIT_SEQ", allocationSize = 1)
	@Column(name = "UNITID")
	private long unitId;
	
	@Column(name = "UNITNAME")
	private String unitName;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CATEGORYID",referencedColumnName = "CATEGORIESID", nullable = false)
	private Category category;
	
	@Column(name = "STATUS")
	private String status;
	
	@OneToMany(mappedBy = "productionUnit", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ProductionLine> productionLines;
	
	
	public ProductionUnit() {
		super();
		// TODO Auto-generated constructor stub
	}


	public ProductionUnit(long unitId, String unitName, Category category, String status,
			List<ProductionLine> productionLines) {
		super();
		this.unitId = unitId;
		this.unitName = unitName;
		this.category = category;
		this.status = status;
		this.productionLines = productionLines;
	}


	public long getUnitId() {
		return unitId;
	}


	public void setUnitId(long unitId) {
		this.unitId = unitId;
	}


	public String getUnitName() {
		return unitName;
	}


	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}


	public Category getCategory() {
		return category;
	}


	public void setCategory(Category category) {
		this.category = category;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public List<ProductionLine> getProductionLines() {
		return productionLines;
	}


	public void setProductionLines(List<ProductionLine> productionLines) {
		this.productionLines = productionLines;
	}
	
	
	
	
	
	
	
	
}
