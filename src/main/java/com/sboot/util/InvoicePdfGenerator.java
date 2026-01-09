//package com.sboot.util;
//import com.lowagie.text.*;
//import com.lowagie.text.pdf.*;
//import com.sboot.dto.InvoiceResponseDTO;
//import com.sboot.dto.OrderItemDTO;
//import java.awt.Color;
//import java.io.ByteArrayOutputStream;
//
//public class InvoicePdfGenerator {
//
//    public static byte[] generatePdf(InvoiceResponseDTO invoice) throws Exception {
//        Document document = new Document();
//        ByteArrayOutputStream out = new ByteArrayOutputStream();
//
//        PdfWriter.getInstance(document, out);
//        document.open();
//
//        // Company Branding
//        Font companyFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, new Color(0, 102, 204));
//        Paragraph companyName = new Paragraph("OrderCraft", companyFont);
//        companyName.setAlignment(Element.ALIGN_CENTER);
//        document.add(companyName);
//
//        // Invoice Heading
//        Font headingFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Color.BLACK);
//        Paragraph heading = new Paragraph("Invoice for Order #" + invoice.getOrderId(), headingFont);
//        heading.setAlignment(Element.ALIGN_CENTER);
//        document.add(heading);
//        document.add(Chunk.NEWLINE);
//
//        // Customer Details Section
//        Font infoFont = FontFactory.getFont(FontFactory.HELVETICA, 12);
//        document.add(new Paragraph("Customer Name: " + invoice.getCustomerName(), infoFont));
//        document.add(new Paragraph("Email: " + invoice.getCustomerEmail(), infoFont));
//        document.add(new Paragraph("Mobile: " + invoice.getPhoneNumber(), infoFont));
//        document.add(new Paragraph("Address: " + invoice.getBillingAddress(), infoFont));
//        document.add(Chunk.NEWLINE);
//
//        // Product Table with 5 columns
//        PdfPTable table = new PdfPTable(5);
//        table.setWidthPercentage(100);
//        table.setWidths(new int[]{3, 3, 2, 2, 2}); // optional: control column width
//
//        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.WHITE);
//        Color headerBgColor = new Color(0, 102, 204);
//
//        // Header Row
//        String[] headers = {"Product Name", "Category", "Quantity", "Unit Price", "Total"};
//        for (String title : headers) {
//            PdfPCell headerCell = new PdfPCell(new Paragraph(title, headerFont));
//            headerCell.setBackgroundColor(headerBgColor);
//            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//            table.addCell(headerCell);
//        }
//
//        double totalAmount = 0.0;
//
//        // Item Rows
//        for (OrderItemDTO item : invoice.getItems()) {
//            double itemTotal = item.getQuantity() * item.getUnitPrice();
//
//            table.addCell(item.getProductName());
//            table.addCell(item.getCategory());
//            table.addCell(String.valueOf(item.getQuantity()));
//            table.addCell(String.format("₹%.2f", item.getUnitPrice()));
//            table.addCell(String.format("₹%.2f", itemTotal));
//
//            totalAmount += itemTotal;
//        }
//
//        document.add(table);
//        document.add(Chunk.NEWLINE);
//
//        // Totals
//        double gst = totalAmount * 0.18;
//        double finalAmount = totalAmount + gst;
//
//        Font totalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, new Color(0, 102, 0));
//        document.add(new Paragraph("Subtotal: ₹" + String.format("%.2f", totalAmount), totalFont));
//        document.add(new Paragraph("GST (18%): ₹" + String.format("%.2f", gst), totalFont));
//        document.add(new Paragraph("Total Amount to Pay: ₹" + String.format("%.2f", finalAmount), totalFont));
//
//        document.close();
//        return out.toByteArray();
//    }
//}

package com.sboot.util;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import com.sboot.dto.InvoiceResponseDTO;
import com.sboot.dto.OrderItemDTO;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

public class InvoicePdfGenerator {

    public static byte[] generatePdf(InvoiceResponseDTO invoice) throws Exception {
        Document document = new Document(PageSize.A4, 36, 36, 60, 50);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        PdfWriter.getInstance(document, out);
        document.open();

        // 1. Company Branding
        Font companyFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 26, new Color(33, 150, 243));
        Paragraph companyName = new Paragraph("OrderCraft", companyFont);
        companyName.setAlignment(Element.ALIGN_CENTER);
        companyName.setSpacingAfter(10f);
        document.add(companyName);

        // 2. Invoice Title
        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Color.DARK_GRAY);
        Paragraph invoiceTitle = new Paragraph("INVOICE", titleFont);
        invoiceTitle.setAlignment(Element.ALIGN_CENTER);
        invoiceTitle.setSpacingAfter(20f);
        document.add(invoiceTitle);

        // 3. Customer Details
        Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.BLACK);
        Font infoFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

        PdfPTable customerTable = new PdfPTable(2);
        customerTable.setWidthPercentage(100);
        customerTable.setWidths(new float[]{1.5f, 3f});
        customerTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);

        addRow(customerTable, "Invoice Number:", "ORD-" + invoice.getOrderId(), labelFont, infoFont);
        addRow(customerTable, "Customer Name:", invoice.getCustomerName(), labelFont, infoFont);
        addRow(customerTable, "Email:", invoice.getCustomerEmail(), labelFont, infoFont);
        addRow(customerTable, "Mobile:", invoice.getPhoneNumber(), labelFont, infoFont);
        addRow(customerTable, "Address:", invoice.getBillingAddress(), labelFont, infoFont);

        customerTable.setSpacingAfter(20f);
        document.add(customerTable);

        // 4. Item Table
        PdfPTable table = new PdfPTable(5);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{3, 3, 2, 2, 2});
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Color.WHITE);
        Color headerBgColor = new Color(0, 102, 204);

        String[] headers = {"Product", "Category", "Quantity", "Unit Price", "Total"};
        for (String title : headers) {
            PdfPCell headerCell = new PdfPCell(new Phrase(title, headerFont));
            headerCell.setBackgroundColor(headerBgColor);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setPadding(8f);
            table.addCell(headerCell);
        }

        double totalAmount = 0.0;
        Font itemFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

        for (OrderItemDTO item : invoice.getItems()) {
            double itemTotal = item.getQuantity() * item.getUnitPrice();
            totalAmount += itemTotal;

            table.addCell(new PdfPCell(new Phrase(item.getProductName(), itemFont)));
            table.addCell(new PdfPCell(new Phrase(item.getCategory(), itemFont)));
            table.addCell(centeredCell(String.valueOf(item.getQuantity()), itemFont));
            table.addCell(centeredCell(String.format("₹%.2f", item.getUnitPrice()), itemFont));
            table.addCell(centeredCell(String.format("₹%.2f", itemTotal), itemFont));
        }

        document.add(table);

        // 5. Total Section
        double gst = totalAmount * 0.18;
        double finalAmount = totalAmount + gst;

        Font totalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        PdfPTable totals = new PdfPTable(2);
        totals.setWidthPercentage(40);
        totals.setHorizontalAlignment(Element.ALIGN_RIGHT);
        totals.setSpacingBefore(10f);

        addRow(totals, "Subtotal:", "₹" + String.format("%.2f", totalAmount), totalFont, infoFont);
        addRow(totals, "GST (18%):", "₹" + String.format("%.2f", gst), totalFont, infoFont);
        addRow(totals, "Total Amount:", "₹" + String.format("%.2f", finalAmount), totalFont, infoFont);

        document.add(totals);

        // 6. Footer
        Paragraph thanks = new Paragraph("Thank you for your business!", FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 12, Color.GRAY));
        thanks.setAlignment(Element.ALIGN_CENTER);
        thanks.setSpacingBefore(40f);
        document.add(thanks);

        document.close();
        return out.toByteArray();
    }

    private static void addRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setBorder(Rectangle.NO_BORDER);
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value, valueFont));
        valueCell.setBorder(Rectangle.NO_BORDER);
        table.addCell(valueCell);
    }

    private static PdfPCell centeredCell(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(5f);
        return cell;
    }
}


