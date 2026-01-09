package com.sboot.service;

import com.sboot.dto.PurchaseOrderCreateResponse;
import com.sboot.dto.PurchaseOrderInternalResponse;
import com.sboot.entity.Product;
import com.sboot.entity.PurchaseOrder;
import com.sboot.entity.PurchaseOrderItem;
import com.sboot.entity.Supplier;
import com.sboot.repository.PurchaseOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Date;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PurchaseViewOrderServiceTest {

    @Mock
    private PurchaseOrderRepository purchaseOrderRepository;

    @InjectMocks
    private PurchaseViewOrderService service;

    private PurchaseOrder mockOrder;

    @BeforeEach
    void setup() {
        Supplier supplier = new Supplier();
        supplier.setSuppliersId(1L);
        supplier.setSuppliersName("ABC Suppliers");

        Product product = new Product();
        product.setProductsId(10L);
        product.setProductsName("Pen");

        PurchaseOrderItem item = new PurchaseOrderItem();
        item.setPoiId(101L);
        item.setPoiQuantity(5);
        item.setPoiCost(100.0);
        item.setProduct(product);

        mockOrder = new PurchaseOrder();
        mockOrder.setPoId(1L);
        mockOrder.setPoOrderDate(Date.valueOf("2025-07-01").toLocalDate().atStartOfDay());
        mockOrder.setPoExpectedDelivery_date(Date.valueOf("2025-07-10").toLocalDate());
        mockOrder.setPoDeliveryStatus("Pending");
        mockOrder.setSupplier(supplier);
        mockOrder.setItems(Collections.singletonList(item));
    }

    @Test
    void testGetAllPurchaseOrders() {
        when(purchaseOrderRepository.findAllExternalOrders()).thenReturn(List.of(mockOrder));

        List<PurchaseOrderCreateResponse> result = service.getAllPurchaseOrders();

        assertEquals(1, result.size());
        assertEquals("ABC Suppliers", result.get(0).getPoSupplierName());
        assertEquals(1L, result.get(0).getPoId());
        verify(purchaseOrderRepository, times(1)).findAllExternalOrders();
    }

    @Test
    void testGetAllInternalOrders() {
        mockOrder.getSupplier().setSuppliersId(4L); // Set to internal supplier

        when(purchaseOrderRepository.findAllInternalOrders()).thenReturn(List.of(mockOrder));

        List<PurchaseOrderInternalResponse> result = service.getAllInternalOrders();

        assertEquals(1, result.size());
        assertEquals("Pending", result.get(0).getPoDeliveryStatus());
        assertEquals(1, result.get(0).getItems().size());
        verify(purchaseOrderRepository, times(1)).findAllInternalOrders();
    }

    @Test
    void testGetPurchaseOrderById() {
        when(purchaseOrderRepository.findExternalOrderById(1L)).thenReturn(Optional.of(mockOrder));

        PurchaseOrderCreateResponse response = service.getPurchaseOrderById(1L);

        assertNotNull(response);
        assertEquals("ABC Suppliers", response.getPoSupplierName());
        verify(purchaseOrderRepository, times(1)).findExternalOrderById(1L);
    }

    @Test
    void testGetInternalOrderById() {
        mockOrder.getSupplier().setSuppliersId(4L);
        when(purchaseOrderRepository.findInternalOrderById(1L)).thenReturn(Optional.of(mockOrder));

        PurchaseOrderInternalResponse response = service.getInternalOrderById(1L);

        assertNotNull(response);
        assertEquals("Pending", response.getPoDeliveryStatus());
        assertEquals(1, response.getItems().size());
        verify(purchaseOrderRepository, times(1)).findInternalOrderById(1L);
    }

    @Test
    void testGetPurchaseOrderById_NotFound() {
        when(purchaseOrderRepository.findExternalOrderById(99L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class,
                () -> service.getPurchaseOrderById(99L));

        assertTrue(exception.getMessage().contains("not found"));
    }

    @Test
    void testGetInternalOrderById_NotFound() {
        when(purchaseOrderRepository.findInternalOrderById(99L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class,
                () -> service.getInternalOrderById(99L));

        assertTrue(exception.getMessage().contains("not found"));
    }
}
