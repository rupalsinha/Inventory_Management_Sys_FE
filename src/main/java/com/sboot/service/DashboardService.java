package com.sboot.service;


import com.sboot.repository.PurchaseOrderRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final PurchaseOrderRepository repo;

    public DashboardService(PurchaseOrderRepository repo) {
        this.repo = repo;
    }

    public Map<String, Long> getDashboardStats() {
        Map<String, Long> stats = new HashMap<>();

        stats.put("totalCustomerOrders", repo.countCustomerOrders());
        stats.put("deliveredCustomerOrders", repo.countDeliveredCustomerOrders());
        stats.put("totalSupplierOrders", repo.countSupplierOrders());
        stats.put("deliveredSupplierOrders", repo.countDeliveredSupplierOrders());

        return stats;
    }
}
