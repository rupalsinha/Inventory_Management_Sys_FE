package com.sboot.service;

import com.sboot.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AdminDashboardService {

    private final UserRepository userRepository;

    public AdminDashboardService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Map<String, Long> getAdminStats() {
        Map<String, Long> stats = new HashMap<>();

        stats.put("procurementOfficer", userRepository.countProcurementOfficer());
        stats.put("inventoryManager", userRepository.countInventoryManager());
        stats.put("productionManager", userRepository.countProductionManager());

        return stats;
    }
}
