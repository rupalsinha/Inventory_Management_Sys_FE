package com.sboot.dto;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.sboot.entity.PurchaseOrder;
import com.sboot.repository.PurchaseOrderRepository;

import java.util.List;

@Component
public class TrackOrderScheduler {
		@Autowired
		public PurchaseOrderRepository orderRepository;

	    // Runs every 20 seconds
	    @Scheduled(cron = "0 */10 * * * *")
	    public void updateOrderStatus() {
	        List<PurchaseOrder> orders = orderRepository.findAll();

	        for (PurchaseOrder order : orders) {
	            String status = order.getPoDeliveryStatus();

	            if (status == null || status.equalsIgnoreCase("Pending")) {
	                order.setPoDeliveryStatus("In-progress");
	            } else if (status.equalsIgnoreCase("In-progress")) {
	                order.setPoDeliveryStatus("Dispatched");
	            } else if (status.equalsIgnoreCase("Dispatched")) {
	                order.setPoDeliveryStatus("Delivered");
	            }

	            orderRepository.save(order);
	        }

	        System.out.println("Scheduler ran: updated delivery statuses.");
	    }

}
