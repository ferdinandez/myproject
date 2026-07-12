package com.expensetracker.ui;

import com.expensetracker.model.Transaction;
import com.expensetracker.model.User;
import com.expensetracker.service.*;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.List;

/**
 * Frame untuk generate dan export laporan keuangan
 */
public class ReportFrame extends JFrame {
    
    private final User currentUser;
    private final TransactionService transactionService;
    private final ReportService reportService;
    private final ExportService exportService;
    
    private JDateChooser startDateChooser;
    private JDateChooser endDateChooser;
    private JTextArea reportTextArea;
    
    private List<Transaction> currentTransactions;
    private double currentIncome;
    private double currentExpense;
    private Map<String, Double> currentCategoryBreakdown;
    
    private final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    
    // Modern colors
    private static final Color PRIMARY_COLOR = new Color(79, 70, 229);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color INFO_COLOR = new Color(14, 165, 233);
    private static final Color BACKGROUND = new Color(249, 250, 251);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);
    
    public ReportFrame(User user) {
        this.currentUser = user;
        this.transactionService = new TransactionService();
        this.reportService = new ReportService();
        this.exportService = new ExportService();
        
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Laporan Keuangan");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        
        // Filter panel
        JPanel filterPanel = createFilterPanel();
        
        // Report display
        JPanel reportPanel = createReportPanel();
        
        // Action buttons
        JPanel actionPanel = createActionPanel();
        
        JPanel topPanel = new JPanel(new BorderLayout(0, 15));
        topPanel.setBackground(BACKGROUND);
        topPanel.add(headerPanel, BorderLayout.NORTH);
        topPanel.add(filterPanel, BorderLayout.CENTER);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(reportPanel, BorderLayout.CENTER);
        mainPanel.add(actionPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);
        
        JLabel titleLabel = new JLabel("📊 Laporan Keuangan");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        
        JButton closeButton = createModernButton("Tutup", DANGER_COLOR, false);
        closeButton.addActionListener(e -> dispose());
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(closeButton, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createFilterPanel() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel headerLabel = new JLabel("🗓️ Pilih Periode Laporan");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        headerLabel.setForeground(TEXT_PRIMARY);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(headerLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Quick filter buttons
        JPanel quickFilterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        quickFilterPanel.setBackground(CARD_BG);
        quickFilterPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        
        JButton thisMonthBtn = createQuickFilterButton("Bulan Ini");
        JButton lastMonthBtn = createQuickFilterButton("Bulan Lalu");
        JButton thisYearBtn = createQuickFilterButton("Tahun Ini");
        JButton last30DaysBtn = createQuickFilterButton("30 Hari Terakhir");
        
        thisMonthBtn.addActionListener(e -> setThisMonth());
        lastMonthBtn.addActionListener(e -> setLastMonth());
        thisYearBtn.addActionListener(e -> setThisYear());
        last30DaysBtn.addActionListener(e -> setLast30Days());
        
        quickFilterPanel.add(thisMonthBtn);
        quickFilterPanel.add(lastMonthBtn);
        quickFilterPanel.add(thisYearBtn);
        quickFilterPanel.add(last30DaysBtn);
        
        card.add(quickFilterPanel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Custom date range
        JLabel customLabel = new JLabel("Atau pilih periode custom:");
        customLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        customLabel.setForeground(TEXT_SECONDARY);
        customLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(customLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Date range
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        datePanel.setBackground(CARD_BG);
        datePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        
        // Start date
        JPanel startPanel = new JPanel();
        startPanel.setLayout(new BoxLayout(startPanel, BoxLayout.Y_AXIS));
        startPanel.setBackground(CARD_BG);
        
        JLabel startLabel = new JLabel("Dari Tanggal:");
        startLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        startLabel.setForeground(TEXT_PRIMARY);
        
        startDateChooser = new JDateChooser();
        startDateChooser.setPreferredSize(new Dimension(180, 38));
        startDateChooser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        // Set default to start of current month
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        startDateChooser.setDate(cal.getTime());
        
        startPanel.add(startLabel);
        startPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        startPanel.add(startDateChooser);
        
        // End date
        JPanel endPanel = new JPanel();
        endPanel.setLayout(new BoxLayout(endPanel, BoxLayout.Y_AXIS));
        endPanel.setBackground(CARD_BG);
        
        JLabel endLabel = new JLabel("Sampai Tanggal:");
        endLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        endLabel.setForeground(TEXT_PRIMARY);
        
        endDateChooser = new JDateChooser();
        endDateChooser.setDate(new Date());
        endDateChooser.setPreferredSize(new Dimension(180, 38));
        endDateChooser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        endPanel.add(endLabel);
        endPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        endPanel.add(endDateChooser);
        
        // Generate button
        JButton generateButton = createModernButton("📈 Generate Laporan", PRIMARY_COLOR, false);
        generateButton.setPreferredSize(new Dimension(180, 38));
        generateButton.addActionListener(e -> generateReport());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(CARD_BG);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 17)));
        buttonPanel.add(generateButton);
        
        datePanel.add(startPanel);
        datePanel.add(endPanel);
        datePanel.add(buttonPanel);
        
        card.add(datePanel);
        
        return card;
    }
    
    private JButton createQuickFilterButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isRollover()) {
                    g2d.setColor(new Color(INFO_COLOR.getRed(), INFO_COLOR.getGreen(), INFO_COLOR.getBlue(), 20));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                }
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setForeground(INFO_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(INFO_COLOR, 1, true),
            new EmptyBorder(6, 12, 6, 12)
        ));
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 32));
        
        return button;
    }
    
    private void setThisMonth() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        startDateChooser.setDate(cal.getTime());
        
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        endDateChooser.setDate(cal.getTime());
    }
    
    private void setLastMonth() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, -1);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        startDateChooser.setDate(cal.getTime());
        
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        endDateChooser.setDate(cal.getTime());
    }
    
    private void setThisYear() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.MONTH, Calendar.JANUARY);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        startDateChooser.setDate(cal.getTime());
        
        cal.set(Calendar.MONTH, Calendar.DECEMBER);
        cal.set(Calendar.DAY_OF_MONTH, 31);
        endDateChooser.setDate(cal.getTime());
    }
    
    private void setLast30Days() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -30);
        startDateChooser.setDate(cal.getTime());
        
        cal = Calendar.getInstance();
        endDateChooser.setDate(cal.getTime());
    }
    
    private JPanel createReportPanel() {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel headerLabel = new JLabel("📄 Hasil Laporan");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        headerLabel.setForeground(TEXT_PRIMARY);
        
        reportTextArea = new JTextArea();
        reportTextArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        reportTextArea.setEditable(false);
        reportTextArea.setLineWrap(true);
        reportTextArea.setWrapStyleWord(true);
        reportTextArea.setText("Silakan pilih periode dan klik 'Generate Laporan' untuk melihat hasil.");
        reportTextArea.setBackground(new Color(248, 248, 248));
        reportTextArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(reportTextArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        
        card.add(headerLabel, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        panel.setBackground(BACKGROUND);
        
        JButton exportPDFButton = createModernButton("📄 Export ke PDF", DANGER_COLOR, false);
        JButton exportExcelButton = createModernButton("📊 Export ke Excel", SUCCESS_COLOR, false);
        
        exportPDFButton.addActionListener(e -> exportToPDF());
        exportExcelButton.addActionListener(e -> exportToExcel());
        
        panel.add(exportPDFButton);
        panel.add(exportExcelButton);
        
        return panel;
    }
    
    private JButton createModernButton(String text, Color bgColor, boolean isOutline) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (!isOutline) {
                    Color color = bgColor;
                    if (!isEnabled()) {
                        color = new Color(156, 163, 175);
                    } else if (getModel().isPressed()) {
                        color = bgColor.darker();
                    } else if (getModel().isRollover()) {
                        color = bgColor.brighter();
                    }
                    g2d.setColor(color);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                }
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(isOutline ? bgColor : Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(isOutline);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(160, 38));
        
        if (isOutline) {
            button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bgColor, 2, true),
                new EmptyBorder(6, 16, 6, 16)
            ));
        } else {
            button.setBorder(new EmptyBorder(8, 18, 8, 18));
        }
        
        return button;
    }
    
    private void generateReport() {
        if (startDateChooser.getDate() == null || endDateChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this,
                "Harap pilih tanggal mulai dan tanggal akhir",
                "Validasi",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        LocalDate startDate = startDateChooser.getDate().toInstant()
            .atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDate = endDateChooser.getDate().toInstant()
            .atZone(ZoneId.systemDefault()).toLocalDate();
        
        if (startDate.isAfter(endDate)) {
            JOptionPane.showMessageDialog(this,
                "Tanggal mulai harus lebih awal dari tanggal akhir",
                "Validasi",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Get data
        currentTransactions = transactionService.getTransactionsByDateRange(
            currentUser.getId(), startDate, endDate);
        
        ReportService.FinancialReport report = reportService.generateReport(
            currentUser.getId(), startDate, endDate);
        
        currentIncome = report.getTotalIncome();
        currentExpense = report.getTotalExpense();
        currentCategoryBreakdown = reportService.getCategoryBreakdown(
            currentUser.getId(), startDate, endDate);
        
        // Display report
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════════════════════════════\n");
        sb.append("                    LAPORAN KEUANGAN                          \n");
        sb.append("═══════════════════════════════════════════════════════════════\n\n");
        
        sb.append("Pengguna      : ").append(currentUser.getUsername()).append("\n");
        sb.append("Periode       : ").append(startDate).append(" s/d ").append(endDate).append("\n");
        sb.append("Tanggal Cetak : ").append(LocalDate.now()).append("\n\n");
        
        sb.append("───────────────────────────────────────────────────────────────\n");
        sb.append("                          RINGKASAN                           \n");
        sb.append("───────────────────────────────────────────────────────────────\n\n");
        
        sb.append(String.format("%-30s : %s\n", "Total Pemasukan", currencyFormat.format(currentIncome)));
        sb.append(String.format("%-30s : %s\n", "Total Pengeluaran", currencyFormat.format(currentExpense)));
        sb.append(String.format("%-30s : %s\n", "Saldo", currencyFormat.format(report.getBalance())));
        sb.append(String.format("%-30s : %d\n\n", "Jumlah Transaksi", report.getTransactionCount()));
        
        // Category breakdown
        if (!currentCategoryBreakdown.isEmpty()) {
            sb.append("───────────────────────────────────────────────────────────────\n");
            sb.append("                   RINCIAN PER KATEGORI                       \n");
            sb.append("───────────────────────────────────────────────────────────────\n\n");
            
            sb.append(String.format("%-20s %20s %15s\n", "Kategori", "Jumlah", "Persentase"));
            sb.append("───────────────────────────────────────────────────────────────\n");
            
            for (Map.Entry<String, Double> entry : currentCategoryBreakdown.entrySet()) {
                double percentage = (currentExpense > 0) ? (entry.getValue() / currentExpense * 100) : 0;
                String category = mapCategoryToIndonesian(entry.getKey());
                sb.append(String.format("%-20s %20s %14.1f%%\n", 
                    category, 
                    currencyFormat.format(entry.getValue()), 
                    percentage));
            }
            sb.append("\n");
        }
        
        // Top transactions
        if (!currentTransactions.isEmpty()) {
            sb.append("───────────────────────────────────────────────────────────────\n");
            sb.append("                    TRANSAKSI TERAKHIR                        \n");
            sb.append("───────────────────────────────────────────────────────────────\n\n");
            
            int limit = Math.min(10, currentTransactions.size());
            for (int i = 0; i < limit; i++) {
                Transaction t = currentTransactions.get(i);
                String type = t.getType().toString().equalsIgnoreCase("income") ? "Pemasukan" : "Pengeluaran";
                sb.append(String.format("%s - %s (%s): %s\n", 
                    t.getDate(), 
                    t.getTitle(), 
                    type,
                    currencyFormat.format(t.getAmount())));
            }
            
            if (currentTransactions.size() > 10) {
                sb.append("\n... dan ").append(currentTransactions.size() - 10).append(" transaksi lainnya\n");
            }
        }
        
        sb.append("\n═══════════════════════════════════════════════════════════════\n");
        sb.append("           Generated by Smart Expense Tracker                 \n");
        sb.append("═══════════════════════════════════════════════════════════════\n");
        
        reportTextArea.setText(sb.toString());
        reportTextArea.setCaretPosition(0);
    }
    
    private void exportToPDF() {
        if (currentTransactions == null) {
            JOptionPane.showMessageDialog(this,
                "Harap generate laporan terlebih dahulu",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export ke PDF");
        fileChooser.setFileFilter(new FileNameExtensionFilter("PDF Files (*.pdf)", "pdf"));
        
        String defaultFileName = "Laporan_" + LocalDate.now() + ".pdf";
        fileChooser.setSelectedFile(new File(defaultFileName));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String filePath = file.getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".pdf")) {
                filePath += ".pdf";
            }
            
            try {
                LocalDate startDate = startDateChooser.getDate().toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();
                LocalDate endDate = endDateChooser.getDate().toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();
                
                exportService.exportToPDF(
                    filePath,
                    currentUser.getUsername(),
                    startDate,
                    endDate,
                    currentTransactions,
                    currentIncome,
                    currentExpense,
                    currentCategoryBreakdown
                );
                
                JOptionPane.showMessageDialog(this,
                    "Laporan berhasil di-export ke PDF!\n" + filePath,
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Gagal export ke PDF: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }
    
    private void exportToExcel() {
        if (currentTransactions == null) {
            JOptionPane.showMessageDialog(this,
                "Harap generate laporan terlebih dahulu",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export ke Excel");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx"));
        
        String defaultFileName = "Laporan_" + LocalDate.now() + ".xlsx";
        fileChooser.setSelectedFile(new File(defaultFileName));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String filePath = file.getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".xlsx")) {
                filePath += ".xlsx";
            }
            
            try {
                LocalDate startDate = startDateChooser.getDate().toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();
                LocalDate endDate = endDateChooser.getDate().toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();
                
                exportService.exportToExcel(
                    filePath,
                    currentUser.getUsername(),
                    startDate,
                    endDate,
                    currentTransactions,
                    currentIncome,
                    currentExpense,
                    currentCategoryBreakdown
                );
                
                JOptionPane.showMessageDialog(this,
                    "Laporan berhasil di-export ke Excel!\n" + filePath,
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Gagal export ke Excel: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }
    
    private String mapCategoryToIndonesian(String categoryEn) {
        switch (categoryEn) {
            case "Salary": return "Gaji";
            case "Freelance": return "Freelance";
            case "Investment": return "Investasi";
            case "Gift": return "Hadiah";
            case "Food": return "Makanan";
            case "Transport": return "Transportasi";
            case "Entertainment": return "Hiburan";
            case "Bills": return "Tagihan";
            case "Shopping": return "Belanja";
            case "Health": return "Kesehatan";
            case "Education": return "Pendidikan";
            default: return "Lainnya";
        }
    }
}
