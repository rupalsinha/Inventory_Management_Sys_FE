package com.sboot.service;
import com.sboot.dto.InvoiceResponseDTO;
import com.sboot.dto.OrderItemDTO;
import com.sboot.entity.Customer;
import com.sboot.entity.PurchaseOrder;
import com.sboot.repository.PurchaseOrdersRepository;
import com.sboot.service.MailService.MailService;
import com.sboot.util.InvoicePdfGenerator;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceServiceImpl implements InvoiceService {

	@Autowired
    private PurchaseOrdersRepository purchaseOrdersRepository;
	
	@Autowired
	MailService mailService;
 
    @Override
    public InvoiceResponseDTO generateInvoice(Long orderId) {
        // Fetch the order by ID
        PurchaseOrder order = purchaseOrdersRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found for ID: " + orderId));
 
        // Get customer from the order
        Customer customer = order.getCustomer();
        if (customer == null) {
            throw new RuntimeException("No customer associated with order ID: " + orderId);
        }
 
        // Build the item list
        List<OrderItemDTO> items = order.getItems().stream()
                .map(item -> {
                    String productName = item.getProduct() != null
                            ? item.getProduct().getProductsName()
                            : "Unknown Product";
                    String category = (item.getProduct() != null && item.getProduct().getCategory() != null)
                            ? item.getProduct().getCategory().getCategoryName()
                            : "Unknown Category";
                    return new OrderItemDTO(
                            productName,
                            category,
                            item.getPoiQuantity(),
                            item.getPoiCost()
                    );
                })
                .collect(Collectors.toList());
 
        // Construct and return the invoice DTO
        return new InvoiceResponseDTO(
                order.getPoId(),
                safe(customer.getCustomerAddress()),
                safe(customer.getCustomerMobile()),
                safe(customer.getCustomerName()),
                safe(customer.getCustomerEmail()),
                items
                
        );
    }
    // Null-safe utility
    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
	@Override
	public void sendInvoiceEmail(Long orderId) {
		try {

            // Generate invoice details

            InvoiceResponseDTO invoice = generateInvoice(orderId);
            
            
            
            // Generate PDF

            byte[] pdfBytes = InvoicePdfGenerator.generatePdf(invoice);
 
            if (pdfBytes == null || pdfBytes.length == 0) {
                throw new RuntimeException("Generated PDF is empty or null");
            }

            String paymentLink = "http://localhost:4200/payment?orderId=" + orderId ;
            
            String htmlContent = "<html><body>" +
                    "Hi " + invoice.getCustomerName() + ",<br><br>" +
                    "Please find attached your invoice for Order #" + orderId + ".<br><br>" +
                  //  "<b>Total Amount:</b> ₹" + invoice.getTotalAmount() + "<br><br>" +
                    "<a href='" + paymentLink + "' " +
                    "style='display: inline-block; padding: 10px 20px; background-color: #28a745; color: white; text-decoration: none; border-radius: 5px;'>Pay Now</a><br><br>" +
                    "Thanks,<br>OrderCraft Team" +
                    "</body></html>";
            
            
            mailService.sendInvoiceEmail(
                    invoice.getCustomerEmail(),
                    "Your Invoice for Order #" + orderId,
                    htmlContent, // ✅ Send full HTML
                    "Invoice_" + orderId + ".pdf",
                    pdfBytes
            );
 
        } catch (MessagingException e) {

            throw new RuntimeException("Failed to send invoice email: " + e.getMessage(), e);

        } catch (Exception e) {

            throw new RuntimeException("Failed to generate invoice PDF: " + e.getMessage(), e);

        }

 
		
	}
}