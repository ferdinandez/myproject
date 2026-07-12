package com.expensetracker.service;

import com.expensetracker.model.Transaction;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

import java.io.FileOutputStream;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Service untuk export laporan ke PDF dan Excel
 */
public class ExportService {
    
    private final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale.Builder().setLanguage("id").setRegion("ID").build());
    
    /**
     * Export laporan ke PDF
     */
    public void exportToPDF(String filePath, String username, LocalDate startDate, LocalDate endDate,
                           List<Transaction> transactions, double totalIncome, double totalExpense,
                           Map<String, Double> categoryBreakdown) throws Exception {
        
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();
        
        // Fonts - explicitly using iText Font
        com.itextpdf.text.Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
        com.itextpdf.text.Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK);
        com.itextpdf.text.Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.BLACK);
        com.itextpdf.text.Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.BLACK);
        
        // Title
        Paragraph title = new Paragraph("LAPORAN KEUANGAN", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(10);
        document.add(title);
        
        // Info
        Paragraph info = new Paragraph();
        info.setFont(normalFont);
        info.add("Pengguna: " + username + "\n");
        info.add("Periode: " + startDate + " s/d " + endDate + "\n");
        info.add("Tanggal Cetak: " + LocalDate.now() + "\n");
        info.setSpacingAfter(20);
        document.add(info);
        
        // Summary
        document.add(new Paragraph("RINGKASAN", headerFont));
        
        PdfPTable summaryTable = new PdfPTable(2);
        summaryTable.setWidthPercentage(100);
        summaryTable.setSpacingBefore(10);
        summaryTable.setSpacingAfter(20);
        
        // Header
        PdfPCell headerCell1 = new PdfPCell(new Phrase("Keterangan", boldFont));
        headerCell1.setBackgroundColor(new BaseColor(240, 240, 240));
        headerCell1.setPadding(8);
        summaryTable.addCell(headerCell1);
        
        PdfPCell headerCell2 = new PdfPCell(new Phrase("Jumlah", boldFont));
        headerCell2.setBackgroundColor(new BaseColor(240, 240, 240));
        headerCell2.setPadding(8);
        summaryTable.addCell(headerCell2);
        
        // Data
        addSummaryRow(summaryTable, "Total Pemasukan", currencyFormat.format(totalIncome), normalFont, new BaseColor(220, 255, 220));
        addSummaryRow(summaryTable, "Total Pengeluaran", currencyFormat.format(totalExpense), normalFont, new BaseColor(255, 220, 220));
        
        double balance = totalIncome - totalExpense;
        BaseColor balanceColor = balance >= 0 ? new BaseColor(220, 255, 220) : new BaseColor(255, 220, 220);
        addSummaryRow(summaryTable, "Saldo", currencyFormat.format(balance), boldFont, balanceColor);
        
        addSummaryRow(summaryTable, "Jumlah Transaksi", String.valueOf(transactions.size()), normalFont, BaseColor.WHITE);
        
        document.add(summaryTable);
        
        // Category Breakdown
        if (!categoryBreakdown.isEmpty()) {
            document.add(new Paragraph("RINCIAN PER KATEGORI", headerFont));
            
            PdfPTable categoryTable = new PdfPTable(3);
            categoryTable.setWidthPercentage(100);
            categoryTable.setWidths(new float[]{3, 2, 1});
            categoryTable.setSpacingBefore(10);
            categoryTable.setSpacingAfter(20);
            
            // Header
            addCellHeader(categoryTable, "Kategori", boldFont);
            addCellHeader(categoryTable, "Jumlah", boldFont);
            addCellHeader(categoryTable, "Persentase", boldFont);
            
            // Data
            for (Map.Entry<String, Double> entry : categoryBreakdown.entrySet()) {
                double percentage = (totalExpense > 0) ? (entry.getValue() / totalExpense * 100) : 0;
                
                PdfPCell cell1 = new PdfPCell(new Phrase(mapCategoryToIndonesian(entry.getKey()), normalFont));
                cell1.setPadding(5);
                categoryTable.addCell(cell1);
                
                PdfPCell cell2 = new PdfPCell(new Phrase(currencyFormat.format(entry.getValue()), normalFont));
                cell2.setPadding(5);
                categoryTable.addCell(cell2);
                
                PdfPCell cell3 = new PdfPCell(new Phrase(String.format("%.1f%%", percentage), normalFont));
                cell3.setPadding(5);
                categoryTable.addCell(cell3);
            }
            
            document.add(categoryTable);
        }
        
        // Transactions
        document.add(new Paragraph("DAFTAR TRANSAKSI", headerFont));
        
        PdfPTable transactionTable = new PdfPTable(5);
        transactionTable.setWidthPercentage(100);
        transactionTable.setWidths(new float[]{2, 3, 2, 2, 2});
        transactionTable.setSpacingBefore(10);
        
        // Header
        addCellHeader(transactionTable, "Tanggal", boldFont);
        addCellHeader(transactionTable, "Judul", boldFont);
        addCellHeader(transactionTable, "Jenis", boldFont);
        addCellHeader(transactionTable, "Kategori", boldFont);
        addCellHeader(transactionTable, "Jumlah", boldFont);
        
        // Data
        for (Transaction t : transactions) {
            addCellData(transactionTable, t.getDate().toString(), normalFont);
            addCellData(transactionTable, t.getTitle(), normalFont);
            
            String type = t.getType().toString().equalsIgnoreCase("income") ? "Pemasukan" : "Pengeluaran";
            addCellData(transactionTable, type, normalFont);
            
            addCellData(transactionTable, mapCategoryToIndonesian(t.getCategory()), normalFont);
            addCellData(transactionTable, currencyFormat.format(t.getAmount()), normalFont);
        }
        
        document.add(transactionTable);
        
        // Footer
        Paragraph footer = new Paragraph("\n\n--- Generated by Smart Expense Tracker ---", 
            FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 8, BaseColor.GRAY));
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);
        
        document.close();
    }
    
    /**
     * Export laporan ke Excel
     */
    public void exportToExcel(String filePath, String username, LocalDate startDate, LocalDate endDate,
                              List<Transaction> transactions, double totalIncome, double totalExpense,
                              Map<String, Double> categoryBreakdown) throws Exception {
        
        try (XSSFWorkbook workbook = new XSSFWorkbook();
             FileOutputStream outputStream = new FileOutputStream(filePath)) {
        
        // Create styles
        CellStyle headerStyle = createHeaderStyle(workbook);
        CellStyle dataStyle = createDataStyle(workbook);
        CellStyle currencyStyle = createCurrencyStyle(workbook);
        CellStyle titleStyle = createTitleStyle(workbook);
        
        // Sheet 1: Summary
        Sheet summarySheet = workbook.createSheet("Ringkasan");
        int rowNum = 0;
        
        // Title
        Row titleRow = summarySheet.createRow(rowNum++);
        Cell titleCell = titleRow.createCell(0);
        titleCell.setCellValue("LAPORAN KEUANGAN");
        titleCell.setCellStyle(titleStyle);
        rowNum++;
        
        // Info
        createInfoRow(summarySheet, rowNum++, "Pengguna:", username, dataStyle);
        createInfoRow(summarySheet, rowNum++, "Periode:", startDate + " s/d " + endDate, dataStyle);
        createInfoRow(summarySheet, rowNum++, "Tanggal Cetak:", LocalDate.now().toString(), dataStyle);
        rowNum++;
        
        // Summary header
        Row summaryHeaderRow = summarySheet.createRow(rowNum++);
        Cell summaryHeaderCell = summaryHeaderRow.createCell(0);
        summaryHeaderCell.setCellValue("RINGKASAN");
        summaryHeaderCell.setCellStyle(headerStyle);
        
        // Summary data
        createSummaryRow(summarySheet, rowNum++, "Total Pemasukan", totalIncome, dataStyle, currencyStyle);
        createSummaryRow(summarySheet, rowNum++, "Total Pengeluaran", totalExpense, dataStyle, currencyStyle);
        createSummaryRow(summarySheet, rowNum++, "Saldo", totalIncome - totalExpense, dataStyle, currencyStyle);
        createSummaryRow(summarySheet, rowNum++, "Jumlah Transaksi", transactions.size(), dataStyle, dataStyle);
        
        // Auto-size columns
        summarySheet.autoSizeColumn(0);
        summarySheet.autoSizeColumn(1);
        
        // Sheet 2: Category Breakdown
        if (!categoryBreakdown.isEmpty()) {
            Sheet categorySheet = workbook.createSheet("Rincian Kategori");
            int catRowNum = 0;
            
            // Header
            Row catHeaderRow = categorySheet.createRow(catRowNum++);
            createHeaderCell(catHeaderRow, 0, "Kategori", headerStyle);
            createHeaderCell(catHeaderRow, 1, "Jumlah", headerStyle);
            createHeaderCell(catHeaderRow, 2, "Persentase", headerStyle);
            
            // Data
            for (Map.Entry<String, Double> entry : categoryBreakdown.entrySet()) {
                Row catRow = categorySheet.createRow(catRowNum++);
                double percentage = (totalExpense > 0) ? (entry.getValue() / totalExpense * 100) : 0;
                
                Cell cell0 = catRow.createCell(0);
                cell0.setCellValue(mapCategoryToIndonesian(entry.getKey()));
                cell0.setCellStyle(dataStyle);
                
                Cell cell1 = catRow.createCell(1);
                cell1.setCellValue(entry.getValue());
                cell1.setCellStyle(currencyStyle);
                
                Cell cell2 = catRow.createCell(2);
                cell2.setCellValue(percentage / 100);
                CellStyle percentStyle = workbook.createCellStyle();
                percentStyle.cloneStyleFrom(dataStyle);
                percentStyle.setDataFormat(workbook.createDataFormat().getFormat("0.0%"));
                cell2.setCellStyle(percentStyle);
            }
            
            categorySheet.autoSizeColumn(0);
            categorySheet.autoSizeColumn(1);
            categorySheet.autoSizeColumn(2);
        }
        
        // Sheet 3: Transactions
        Sheet transactionSheet = workbook.createSheet("Daftar Transaksi");
        int transRowNum = 0;
        
        // Header
        Row transHeaderRow = transactionSheet.createRow(transRowNum++);
        createHeaderCell(transHeaderRow, 0, "Tanggal", headerStyle);
        createHeaderCell(transHeaderRow, 1, "Judul", headerStyle);
        createHeaderCell(transHeaderRow, 2, "Jenis", headerStyle);
        createHeaderCell(transHeaderRow, 3, "Kategori", headerStyle);
        createHeaderCell(transHeaderRow, 4, "Jumlah", headerStyle);
        createHeaderCell(transHeaderRow, 5, "Deskripsi", headerStyle);
        
        // Data
        for (Transaction t : transactions) {
            Row transRow = transactionSheet.createRow(transRowNum++);
            
            Cell cell0 = transRow.createCell(0);
            cell0.setCellValue(t.getDate().toString());
            cell0.setCellStyle(dataStyle);
            
            Cell cell1 = transRow.createCell(1);
            cell1.setCellValue(t.getTitle());
            cell1.setCellStyle(dataStyle);
            
            String type = t.getType().toString().equalsIgnoreCase("income") ? "Pemasukan" : "Pengeluaran";
            Cell cell2 = transRow.createCell(2);
            cell2.setCellValue(type);
            cell2.setCellStyle(dataStyle);
            
            Cell cell3 = transRow.createCell(3);
            cell3.setCellValue(mapCategoryToIndonesian(t.getCategory()));
            cell3.setCellStyle(dataStyle);
            
            Cell cell4 = transRow.createCell(4);
            cell4.setCellValue(t.getAmount());
            cell4.setCellStyle(currencyStyle);
            
            Cell cell5 = transRow.createCell(5);
            cell5.setCellValue(t.getDescription() != null ? t.getDescription() : "");
            cell5.setCellStyle(dataStyle);
        }
        
        // Auto-size columns
        for (int i = 0; i < 6; i++) {
            transactionSheet.autoSizeColumn(i);
        }
        
        // Write to file
        workbook.write(outputStream);
        }
    }
    
    // Helper methods for PDF
    private void addSummaryRow(PdfPTable table, String label, String value, com.itextpdf.text.Font font, BaseColor bgColor) {
        PdfPCell cell1 = new PdfPCell(new Phrase(label, font));
        cell1.setBackgroundColor(bgColor);
        cell1.setPadding(8);
        table.addCell(cell1);
        
        PdfPCell cell2 = new PdfPCell(new Phrase(value, font));
        cell2.setBackgroundColor(bgColor);
        cell2.setPadding(8);
        table.addCell(cell2);
    }
    
    private void addCellHeader(PdfPTable table, String text, com.itextpdf.text.Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(new BaseColor(240, 240, 240));
        cell.setPadding(8);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }
    
    private void addCellData(PdfPTable table, String text, com.itextpdf.text.Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(5);
        table.addCell(cell);
    }
    
    // Helper methods for Excel
    private CellStyle createHeaderStyle(XSSFWorkbook workbook) {
        CellStyle style = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        return style;
    }
    
    private CellStyle createDataStyle(XSSFWorkbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        return style;
    }
    
    private CellStyle createCurrencyStyle(XSSFWorkbook workbook) {
        CellStyle style = createDataStyle(workbook);
        style.setDataFormat(workbook.createDataFormat().getFormat("Rp #,##0"));
        return style;
    }
    
    private CellStyle createTitleStyle(XSSFWorkbook workbook) {
        CellStyle style = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 16);
        style.setFont(font);
        return style;
    }
    
    private void createInfoRow(Sheet sheet, int rowNum, String label, String value, CellStyle style) {
        Row row = sheet.createRow(rowNum);
        Cell cell0 = row.createCell(0);
        cell0.setCellValue(label);
        cell0.setCellStyle(style);
        
        Cell cell1 = row.createCell(1);
        cell1.setCellValue(value);
        cell1.setCellStyle(style);
    }
    
    private void createSummaryRow(Sheet sheet, int rowNum, String label, double value, CellStyle labelStyle, CellStyle valueStyle) {
        Row row = sheet.createRow(rowNum);
        Cell cell0 = row.createCell(0);
        cell0.setCellValue(label);
        cell0.setCellStyle(labelStyle);
        
        Cell cell1 = row.createCell(1);
        cell1.setCellValue(value);
        cell1.setCellStyle(valueStyle);
    }
    
    private void createHeaderCell(Row row, int col, String value, CellStyle style) {
        Cell cell = row.createCell(col);
        cell.setCellValue(value);
        cell.setCellStyle(style);
    }
    
    private String mapCategoryToIndonesian(String categoryEn) {
        return switch (categoryEn) {
            case "Salary" -> "Gaji";
            case "Freelance" -> "Freelance";
            case "Investment" -> "Investasi";
            case "Gift" -> "Hadiah";
            case "Food" -> "Makanan";
            case "Transport" -> "Transportasi";
            case "Entertainment" -> "Hiburan";
            case "Bills" -> "Tagihan";
            case "Shopping" -> "Belanja";
            case "Health" -> "Kesehatan";
            case "Education" -> "Pendidikan";
            default -> "Lainnya";
        };
    }
}
