package com.sboot.service;

import com.sboot.controller.TrackOrderController;
import com.sboot.entity.PurchaseOrder;
import com.sboot.repository.PurchaseOrderRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.springframework.http.ResponseEntity;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TrackOrderStatusServiceTest {

    @Mock
    private PurchaseOrderRepository purchaseOrderRepository;

    @InjectMocks
    private TrackOrderController purchaseViewOrderService;

    @Test
    void testTrackOrderById_OrderFound() {
        // Arrange
        Long orderId = 1L;
        PurchaseOrder mockOrder = new PurchaseOrder();
        mockOrder.setPoId(orderId);
        mockOrder.setPoDeliveryStatus("Dispatched");

        when(purchaseOrderRepository.findById(orderId)).thenReturn(Optional.of(mockOrder));

        // Act
        ResponseEntity<?> response = purchaseViewOrderService.trackOrderById(orderId);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Order ID: 1, Delivery Status: Dispatched", response.getBody());
    }

    @Test
    void testTrackOrderById_OrderNotFound() {
        // Arrange
        Long orderId = 100L;
        when(purchaseOrderRepository.findById(orderId)).thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> response = purchaseViewOrderService.trackOrderById(orderId);

        // Assert
        assertEquals(404, response.getStatusCodeValue());
        assertNull(response.getBody());
    }
}
