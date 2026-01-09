//package com.sboot.entity;
//
//import jakarta.persistence.*;
//import java.time.LocalDate;
//
//@Entity
//@Table(name = "PRODUCTION_SCHEDULE")
//public class ProductionSchedule {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ps_seq")
//	@SequenceGenerator(name = "ps_seq", sequenceName = "PS_SEQ", allocationSize = 1)
//	@Column(name = "PSID")
//	private Long psId;
//
//    @Column(name = "PSPRODUCTID")
//    private Long psProductId;
//
//    @Column(name = "PSSTARTDATE")
//    private LocalDate psStartDate;
//
//    @Column(name = "PSENDDATE")
//    private LocalDate psEndDate;
//
//    @Column(name = "PSQUANTITY")
//    private Integer psQuantity;
//
//    @Column(name = "PSSTATUS")
//    private String psStatus; // CREATED, IN_PROGRESS, COMPLETED
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "PSPRODUCTID", referencedColumnName = "PRODUCTSID" , insertable = false, updatable = false)
//    private Product product;
//
//    public Product getProduct() {
//        return product;
//    }
//    
//    public void setProduct(Product product) {
//        this.product = product;
//    }
//
//    // Getters and Setters
//    public Long getPsId() { return psId; }
//    public void setPsId(Long psId) { this.psId = psId; }
//
//    public Long getPsProductId() { return psProductId; }
//    public void setPsProductId(Long psProductId) { this.psProductId = psProductId; }
//
//    public LocalDate getPsStartDate() { return psStartDate; }
//    public void setPsStartDate(LocalDate psStartDate) { this.psStartDate = psStartDate; }
//
//    public LocalDate getPsEndDate() { return psEndDate; }
//    public void setPsEndDate(LocalDate psEndDate) { this.psEndDate = psEndDate; }
//
//    public Integer getPsQuantity() { return psQuantity; }
//    public void setPsQuantity(Integer psQuantity) { this.psQuantity = psQuantity; }
//
//    public String getPsStatus() { return psStatus; }
//    public void setPsStatus(String psStatus) { this.psStatus = psStatus; }
//}

package com.sboot.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
 
 
@Entity
@Table(name = "PRODUCTION_SCHEDULE")
public class ProductionSchedule {

@Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ps_seq")
@SequenceGenerator(name = "ps_seq", sequenceName = "PS_SEQ", allocationSize = 1)
@Column(name = "PSID")
private Long psId;

 
@Column(name = "PSPRODUCTID")
private Long psProductId;
 
 
@Column(name = "PSSTARTDATE")
private LocalDate psStartDate;
 
 
@Column(name = "PSENDDATE")
private LocalDate psEndDate;

@Column(name = "PSDEADLINE")
private LocalDate psDeadline;
 
 
@Column(name = "PSQUANTITY")
private Integer psQuantity;
 
 
@Column(name = "PSSTATUS")
private String psStatus; // CREATED, IN_PROGRESS, COMPLETED, PENDING
 
 
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "PS_LINEID", referencedColumnName = "LINEID")
private ProductionLine productionLine;
 
 
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "PSPRODUCTID", referencedColumnName = "PRODUCTSID", insertable = false, updatable = false)
private Product product;



 

// getters & setters
public Long getPsId() { return psId; }
public void setPsId(Long psId) { this.psId = psId; }
public Long getPsProductId() { return psProductId; }
public void setPsProductId(Long psProductId) { this.psProductId = psProductId; }
public LocalDate getPsStartDate() { return psStartDate; }
public void setPsStartDate(LocalDate psStartDate) { this.psStartDate = psStartDate; }
public LocalDate getPsEndDate() { return psEndDate; }
public void setPsEndDate(LocalDate psEndDate) { this.psEndDate = psEndDate; }
public LocalDate getPsDeadline() { return psDeadline; }
public void setPsDeadline(LocalDate psDeadline) { this.psDeadline = psDeadline; }
public Integer getPsQuantity() { return psQuantity; }
public void setPsQuantity(Integer psQuantity) { this.psQuantity = psQuantity; }
public String getPsStatus() { return psStatus; }
public void setPsStatus(String psStatus) { this.psStatus = psStatus; }
public ProductionLine getProductionLine() { return productionLine; }
public void setProductionLine(ProductionLine productionLine) { this.productionLine = productionLine; }
public Product getProduct() { return product; }
public void setProduct(Product product) { this.product = product; }
}