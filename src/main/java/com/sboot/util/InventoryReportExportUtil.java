package com.sboot.util;
 
import com.sboot.dto.StockReportDTO;

import com.sboot.dto.InventoryTransactionReportDTO;

import com.itextpdf.text.*;

import com.itextpdf.text.pdf.*;
 
import java.io.ByteArrayOutputStream;

import java.io.OutputStreamWriter;

import java.time.format.DateTimeFormatter;

import java.util.List;

import java.util.stream.Stream;
 
public class InventoryReportExportUtil {
 
    /** ===== Stock Level Export ===== */
 
    public static byte[] exportStockReportPdf(List<StockReportDTO> report) throws Exception {

        Document document = new Document();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        PdfWriter.getInstance(document, baos);

        document.open();
 
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);

        Paragraph title = new Paragraph("Stock Level Report", font);

        title.setAlignment(Element.ALIGN_CENTER);

        document.add(title);

        document.add(Chunk.NEWLINE);
 
        // 7 columns now (removed Last Updated)

        PdfPTable table = new PdfPTable(8);

        table.setWidthPercentage(100);

        table.setWidths(new int[]{2, 4, 6, 4, 3, 2, 3, 3});
 
        Stream.of("ID", "Name", "Description", "Category", "Unit Price", "Quantity", "Min Threshold", "Max Threshold")
 
                .forEach(header -> {

                    PdfPCell cell = new PdfPCell();

//                    cell.setPhrase(new Phrase(header));

//                    cell.setBackgroundColor(BaseColor.LIGHT_GRAY);

//                    table.addCell(cell);

                    cell.setPhrase(new Phrase(header, 

                            FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE))); // 🔹 Bold white font

                        cell.setBackgroundColor(new BaseColor(0, 102, 204)); // 🔹 Blue background

                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);   // 🔹 Center text

                        cell.setPadding(5); // 🔹 Add some spacing

                        table.addCell(cell);

                });
 
        for (StockReportDTO dto : report) {

            table.addCell(String.valueOf(dto.getProductId()));

            table.addCell(dto.getProductName());

            table.addCell(dto.getProductDescription() != null ? dto.getProductDescription() : "");

            table.addCell(dto.getCategoryName() != null ? dto.getCategoryName() : "");

            table.addCell(String.valueOf(dto.getUnitPrice()));

            PdfPCell qtyCell = new PdfPCell(new Phrase(String.valueOf(dto.getQuantity())));

            if (dto.getQuantity() < dto.getMinThreshold()) {

                qtyCell.setBackgroundColor(BaseColor.RED); // 🔴 Critical low stock

            } else if (dto.getQuantity() >= dto.getMinThreshold() &&

                       dto.getQuantity() < (dto.getMinThreshold() + dto.getMaxThreshold()) / 2) {

                qtyCell.setBackgroundColor(BaseColor.YELLOW); // 🟡 Warning

            } else {

                qtyCell.setBackgroundColor(BaseColor.GREEN); // 🟢 Safe

            }

            qtyCell.setHorizontalAlignment(Element.ALIGN_CENTER);

            table.addCell(qtyCell);

//            table.addCell(String.valueOf(dto.getQuantity()));

            table.addCell(String.valueOf(dto.getMinThreshold()));

            table.addCell(String.valueOf(dto.getMaxThreshold()));

        }
 
        document.add(table);

        document.close();
 
        return baos.toByteArray();

    }
 
    public static byte[] exportStockReportCsv(List<StockReportDTO> report) throws Exception {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        OutputStreamWriter writer = new OutputStreamWriter(baos);
 
        // Header (removed Last Updated)

        writer.write("ID,Name,Description,Category,Unit Price,Quantity,Min Threshold,Max Threshold\n");
 
        for (StockReportDTO dto : report) {

            writer.write(String.format("%d,%s,%s,%s,%.2f,%d,%d,%d\n",

                    dto.getProductId(),

                    dto.getProductName().replaceAll(",", " "), // remove commas from text

                    dto.getProductDescription() != null ? dto.getProductDescription().replaceAll(",", " ") : "",

                    dto.getCategoryName() != null ? dto.getCategoryName().replaceAll(",", " ") : "",

                    dto.getUnitPrice(),

                    dto.getQuantity(),

                    dto.getMinThreshold(),

                    dto.getMaxThreshold()

            ));

        }
 
        writer.flush();

        writer.close();

        return baos.toByteArray();

    }
 
    /** ===== Inventory Transaction Export ===== */
 
    public static byte[] exportTransactionReportPdf(List<InventoryTransactionReportDTO> report) throws Exception {

        Document document = new Document();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        PdfWriter.getInstance(document, baos);

        document.open();
 
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);

        Paragraph title = new Paragraph("Inventory Transaction Report", font);

        title.setAlignment(Element.ALIGN_CENTER);

        document.add(title);

        document.add(Chunk.NEWLINE);
 
//        PdfPTable table = new PdfPTable(5);

//        table.setWidthPercentage(100);

//        table.setWidths(new int[]{2, 4, 3, 2, 3});

        PdfPTable table = new PdfPTable(6);

        table.setWidthPercentage(100);

        table.setWidths(new int[]{2, 5, 3, 2, 3, 4});
 
 
        Stream.of("ID", "Product Name", "Product ID", "Quantity", "Transaction Type", "Date")
 
                .forEach(header -> {

                    PdfPCell cell = new PdfPCell();

//                    cell.setPhrase(new Phrase(header));

//                    cell.setBackgroundColor(BaseColor.LIGHT_GRAY);

//                    table.addCell(cell);

                    cell.setPhrase(new Phrase(header, 

                            FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE))); // 🔹 Bold white font

                        cell.setBackgroundColor(new BaseColor(0, 102, 204)); // 🔹 Blue background

                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);   // 🔹 Center text

                        cell.setPadding(5); // 🔹 Add some spacing

                        table.addCell(cell);

                });
 
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
 
        for (InventoryTransactionReportDTO dto : report) {

            table.addCell(String.valueOf(dto.getTransactionId()));

            table.addCell(dto.getProductName() != null ? dto.getProductName() : "");

            table.addCell(String.valueOf(dto.getProductId()));

            table.addCell(String.valueOf(dto.getQuantity()));

            table.addCell(dto.getTransactionType() != null ? dto.getTransactionType() : "");

            table.addCell(dto.getTransactionDate() != null ? dto.getTransactionDate().format(dtf) : "");

        }
 
        document.add(table);

        document.close();
 
        return baos.toByteArray();

    }
 
    public static byte[] exportTransactionReportCsv(List<InventoryTransactionReportDTO> report) throws Exception {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        OutputStreamWriter writer = new OutputStreamWriter(baos);
 
        // Header

        writer.write("Transaction ID,Product Name,Product ID,Quantity,Transaction Type,Transaction Date\n");
 
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
 
        for (InventoryTransactionReportDTO dto : report) {

            String line = String.format("%d,%s,%d,%d,%s,%s\n",

                    dto.getTransactionId(),

                    dto.getProductName() != null ? dto.getProductName().replaceAll(",", " ") : "",

                    dto.getProductId(),

                    dto.getQuantity(),

                    dto.getTransactionType() != null ? dto.getTransactionType().replaceAll(",", " ") : "",

                    dto.getTransactionDate() != null ? dto.getTransactionDate().format(dtf) : ""

            );

            writer.write(line);

        }
 
        writer.flush();

        writer.close();

        return baos.toByteArray();

    }

}

 