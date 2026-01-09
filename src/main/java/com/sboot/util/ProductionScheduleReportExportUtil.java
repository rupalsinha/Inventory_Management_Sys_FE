package com.sboot.util;

import com.sboot.dto.ProductionScheduleReportDTO;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.stream.Collectors;

public class ProductionScheduleReportExportUtil {

    // Export to CSV
    public static byte[] exportCsv(List<ProductionScheduleReportDTO> schedules) {
        String header = "ScheduleId,ProductId,ProductName,StartDate,EndDate,Quantity,Status\n";
        String data = schedules.stream()
                .map(ps -> ps.getScheduleId() + "," +
                        ps.getProductId() + "," +
                        (ps.getProductName() != null ? ps.getProductName() : "") + "," +
                        (ps.getStartDate() != null ? ps.getStartDate() : "") + "," +
                        (ps.getEndDate() != null ? ps.getEndDate() : "") + "," +
                        (ps.getQuantity() != null ? ps.getQuantity() : "") + "," +
                        (ps.getStatus() != null ? ps.getStatus() : ""))
                .collect(Collectors.joining("\n"));
        return (header + data).getBytes();
    }

    // Export to PDF
    public static byte[] exportPdf(List<ProductionScheduleReportDTO> schedules) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, out);
        document.open();

        document.add(new Paragraph("Production Schedule Report",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));

        document.add(new Paragraph(" ")); // spacing

        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{2, 2, 4, 3, 3, 2, 2});

        String[] headers = {"Schedule ID", "Product ID", "Product Name", "Start Date", "End Date", "Quantity", "Status"};
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, FontFactory.getFont(FontFactory.HELVETICA_BOLD)));
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            table.addCell(cell);
        }

        for (ProductionScheduleReportDTO ps : schedules) {
            table.addCell(String.valueOf(ps.getScheduleId()));
            table.addCell(String.valueOf(ps.getProductId()));
            table.addCell(ps.getProductName() != null ? ps.getProductName() : "");
            table.addCell(ps.getStartDate() != null ? ps.getStartDate().toString() : "");
            table.addCell(ps.getEndDate() != null ? ps.getEndDate().toString() : "");
            table.addCell(ps.getQuantity() != null ? ps.getQuantity().toString() : "");
            table.addCell(ps.getStatus() != null ? ps.getStatus() : "");
        }

        document.add(table);
        document.close();
        return out.toByteArray();
    }
}
