package com.sboot.service;

import com.sboot.dto.ProductionScheduleCreateRequest;
import com.sboot.dto.ProductionScheduleDeadlineDTO;
import com.sboot.dto.ProductionScheduleResponse;
import com.sboot.entity.*;
import com.sboot.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductionScheduleService {

    private final ProductionScheduleRepository scheduleRepo;
    private final ProductRepository productRepo;
    private final InventoryTransactionRepository transactionRepo;
    private final ProductionUnitRepository unitRepo;
    private final ProductionLineRepository lineRepo;
    private final RawMaterialsRepository rawRepo;

    @Autowired
    private RawMaterialsRepository rawMaterialsRepository;

    @Autowired
    private ProductionUnitRepository productionUnitRepository;

    @Autowired
    private ProductionScheduleRepository scheduleRepository;

    @Autowired
    public ProductionScheduleService(
            ProductionScheduleRepository scheduleRepo,
            ProductRepository productRepo,
            InventoryTransactionRepository transactionRepo,
            ProductionUnitRepository unitRepo,
            ProductionLineRepository lineRepo,
            RawMaterialsRepository rawRepo) {
        this.scheduleRepo = scheduleRepo;
        this.productRepo = productRepo;
        this.transactionRepo = transactionRepo;
        this.unitRepo = unitRepo;
        this.lineRepo = lineRepo;
        this.rawRepo = rawRepo;
    }

    // ✅ Count open orders
    private long countOpenOrders(Long productId) {
        return scheduleRepo.countByPsProductIdAndPsStatusIn(
                productId,
                List.of("CREATED", "IN_PROGRESS")
        );
    }

    // ✅ CREATE PRODUCTION ORDER
    @Transactional
    public ProductionScheduleResponse createProductionOrder(ProductionScheduleCreateRequest request) {
        Product product = null;

        if (request.getProductId() != null) {
            product = productRepo.findById(request.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
        } else if (request.getProductName() != null) {
            product = productRepo.searchByName(request.getProductName())
                    .stream().findFirst()
                    .orElseThrow(() -> new RuntimeException("Product not found by name"));
        }

        // ✅ Limit open orders
        if (countOpenOrders(product.getProductsId()) > 1) {
            System.out.println("⚠ Cannot create more than 2 open orders for product.");
            return null;
        }

        // ✅ Check raw materials
        List<RawMaterial> materials = rawRepo.findByProductForUpdate(product.getProductsId());
        int requiredQty = request.getQuantity();

        for (RawMaterial rm : materials) {
            if (rm.getRwQuantity() < requiredQty) {
                int shortage = requiredQty - rm.getRwQuantity();
                ProductionScheduleResponse resp = new ProductionScheduleResponse();
                resp.setProductName(product.getProductsName());
                resp.setErrorMessage("❌ Raw material shortage: " + rm.getRwName() +
                        " | Required: " + requiredQty +
                        " | Available: " + rm.getRwQuantity() +
                        " | Shortfall: " + shortage);
                return resp;
            }
        }

        // ✅ Deduct raw materials
        materials.forEach(rm -> {
            rm.setRwQuantity(rm.getRwQuantity() - requiredQty);
            rawRepo.save(rm);
        });

        // ✅ Assign unit & line
        String categoryName = product.getCategory().getCategoryName();
        ProductionUnit unit = unitRepo.findByCategory_CategoryName(categoryName)
                .orElseThrow(() -> new RuntimeException("No production unit for " + categoryName));

        Optional<ProductionLine> lineOpt = unit.getProductionLines()
                .stream().filter(l -> "AVAILABLE".equalsIgnoreCase(l.getStatus())).findFirst();

        if (lineOpt.isEmpty()) {
            System.out.println("⚠ All lines are busy.");
            return null;
        }

        ProductionLine assignedLine = lineOpt.get();

        // ✅ Create schedule
        int scheduledQty = Math.min(requiredQty, 1000);
        ProductionSchedule schedule = new ProductionSchedule();
        schedule.setPsProductId(product.getProductsId());
        schedule.setPsStartDate(LocalDate.now());
        schedule.setPsEndDate(
                request.getEndDate() != null ? request.getEndDate() : LocalDate.now().plusDays(7));
        schedule.setPsQuantity(scheduledQty);
        schedule.setPsStatus("CREATED");
        schedule.setProduct(product);
        schedule.setProductionLine(assignedLine);
        scheduleRepo.save(schedule);

        assignedLine.setStatus("BUSY");
        lineRepo.save(assignedLine);

        // ✅ Log transaction
        InventoryTransaction tx = new InventoryTransaction();
        tx.setItProductId(product.getProductsId());
        tx.setItPerformedBy(request.getPerformedBy() != null ? request.getPerformedBy() : "SYSTEM");
        tx.setItTransactionDate(Date.from(LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant()));
        tx.setItTransactionType("PRODUCTION_ORDER_CREATED");
        tx.setItQuantity(scheduledQty);
        transactionRepo.save(tx);

        // ✅ Build response
        ProductionScheduleResponse resp = new ProductionScheduleResponse();
        resp.setScheduleId(schedule.getPsId());
        resp.setProductId(product.getProductsId());
        resp.setProductName(product.getProductsName());
        resp.setCategoryName(categoryName);
        resp.setStartDate(schedule.getPsStartDate());
        resp.setEndDate(schedule.getPsEndDate());
        resp.setQuantity(schedule.getPsQuantity());
        resp.setStatus(schedule.getPsStatus());
        resp.setLineId(assignedLine.getLineId());
        resp.setLineName(assignedLine.getLineName());
        resp.setUnitId(unit.getUnitId());
        resp.setUnitName(unit.getUnitName());
        return resp;
    }

    // ✅ Auto-complete production after 3 mins
    @Scheduled(fixedRate = 180000)
    @Transactional
    public void autoReleaseLines() {
        List<ProductionSchedule> schedules = scheduleRepo.findByPsStatus("CREATED");
        LocalDateTime now = LocalDateTime.now();

        for (ProductionSchedule ps : schedules) {
            LocalDateTime start = ps.getPsStartDate().atStartOfDay();
            if (start.plusMinutes(3).isBefore(now)) {
                ps.setPsStatus("COMPLETED");
                scheduleRepo.save(ps);

                ProductionLine line = ps.getProductionLine();
                if (line != null) {
                    line.setStatus("AVAILABLE");
                    lineRepo.save(line);
                    System.out.println("✅ Line released: " + line.getLineName());
                }

                Product product = ps.getProduct();
                if (product != null) {
                    int currentQty = Optional.ofNullable(product.getProductsQuantity()).orElse(0);
                    int produced = ps.getPsQuantity();
                    product.setProductsQuantity(currentQty + produced);
                    productRepo.save(product);
                    System.out.println("📦 Stock updated for " + product.getProductsName());
                }
            }
        }
    }

    // ✅ Fetch all schedules
    public List<ProductionScheduleResponse> getAllSchedules() {
        return scheduleRepo.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private ProductionScheduleResponse convertToResponse(ProductionSchedule schedule) {
        ProductionScheduleResponse res = new ProductionScheduleResponse();
        res.setScheduleId(schedule.getPsId());
        res.setProductId(schedule.getPsProductId());
        res.setProductName(schedule.getProduct() != null ? schedule.getProduct().getProductsName() : "Unknown");
        res.setQuantity(schedule.getPsQuantity());
        res.setStartDate(schedule.getPsStartDate());
        res.setEndDate(schedule.getPsEndDate());
        res.setStatus(schedule.getPsStatus());

        if (schedule.getProductionLine() != null) {
            res.setLineId(schedule.getProductionLine().getLineId());
            res.setLineName(schedule.getProductionLine().getLineName());
            if (schedule.getProductionLine().getProductionUnit() != null) {
                res.setUnitId(schedule.getProductionLine().getProductionUnit().getUnitId());
                res.setUnitName(schedule.getProductionLine().getProductionUnit().getUnitName());
            }
        }
        return res;
    }

    public void setDeadline(Long scheduleId, LocalDate deadline) {
        ProductionSchedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));

        schedule.setPsDeadline(deadline);
        scheduleRepository.save(schedule);
    }

    @Transactional
    public void completeProductionOrder(Long scheduleId, String performedBy) {
        ProductionSchedule schedule = scheduleRepo.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("Production schedule not found"));

        if (!"CREATED".equals(schedule.getPsStatus()) && !"IN_PROGRESS".equals(schedule.getPsStatus())) {
            throw new RuntimeException("Only CREATED or IN_PROGRESS orders can be completed");
        }

        Product product = productRepo.findById(schedule.getPsProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setProductsQuantity(product.getProductsQuantity() + schedule.getPsQuantity());
        productRepo.save(product);

        InventoryTransaction tx = new InventoryTransaction();
        tx.setItProductId(product.getProductsId());
        tx.setItPerformedBy(performedBy);
        tx.setItTransactionDate(Date.from(LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant()));
        tx.setItTransactionType("PRODUCTION_COMPLETED");
        tx.setItQuantity(schedule.getPsQuantity());
        transactionRepo.save(tx);

        schedule.setPsStatus("COMPLETED");
        schedule.setPsEndDate(LocalDate.now());
        scheduleRepo.save(schedule);

        // ✅ Release line
        ProductionLine line = schedule.getProductionLine();
        if (line != null) {
            line.setStatus("AVAILABLE");
            lineRepo.save(line);
        }
    }

    private boolean hasOpenOrder(Long productId) {
        return scheduleRepo.findOpenProductionOrder(productId).isPresent();
    }

    /* Dashboard data....................*/
    public long getTotalOrders() {
        return scheduleRepository.count();
    }

    public int getTotalActiveUnits() {
        List<ProductionUnit> units = productionUnitRepository.findAll();
        return (int) units.stream()
                .filter(unit -> "ACTIVE".equalsIgnoreCase(unit.getStatus()))
                .count();
    }

    public Map<Long, Integer> getRawMaterialStockByProduct() {
        return rawMaterialsRepository.findAll()
                .stream()
                .filter(rm -> rm.getProduct() != null && rm.getProduct().getProductsId() != null)
                .collect(Collectors.groupingBy(
                        rm -> rm.getProduct().getProductsId(),
                        Collectors.summingInt(rm -> rm.getRwQuantity() != null ? rm.getRwQuantity() : 0)
                ));
    }

    public List<ProductionScheduleDeadlineDTO> getAllSchedulesWithDeadlines() {
        return scheduleRepository.findAll().stream()
                .filter(schedule -> schedule.getPsDeadline() != null)
                .map(schedule -> new ProductionScheduleDeadlineDTO(
                        schedule.getPsId(),
                        schedule.getPsProductId(),
                        schedule.getPsDeadline(),
                        schedule.getPsStatus(),
                        schedule.getPsQuantity()
                ))
                .toList();
    }

    @Scheduled(cron = "0 */10 * * * *") // every 10 minutes
    public void autoCreateLowStockOrders() {
        List<Product> lowStockProducts = productRepo.findLowStockProducts();

        for (Product product : lowStockProducts) {
            if (hasOpenOrder(product.getProductsId())) continue;

            int orderQuantity = product.getMaxThreshold() - product.getProductsQuantity();
            if (orderQuantity <= 0) continue;

            ProductionScheduleCreateRequest request = new ProductionScheduleCreateRequest();
            request.setProductId(product.getProductsId());
            request.setQuantity(orderQuantity);
            request.setPerformedBy("AUTO");

            try {
                ProductionScheduleResponse res = createProductionOrder(request);
                if (res != null) {
                    System.out.println("Auto-created order for " +
                            product.getProductsName() + " Qty: " + orderQuantity);
                } else {
                    System.out.println("Skipped auto order: lines busy for product " + product.getProductsName());
                }
            } catch (Exception e) {
                System.out.println("Failed auto order: " + e.getMessage());
            }
        }
    }
}
