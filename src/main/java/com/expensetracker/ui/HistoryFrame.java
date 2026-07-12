package com.expensetracker.ui;

import com.expensetracker.model.Transaction;
import com.expensetracker.model.User;
import com.expensetracker.service.SearchService;
import com.expensetracker.service.SortService;
import com.expensetracker.service.TransactionService;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Layar riwayat transaksi dengan fitur pencarian, sort, dan delete
 */
public class HistoryFrame extends JFrame {
    
    private final User currentUser;
    private final TransactionService transactionService;
    private final SearchService searchService;
    private final SortService sortService;
    
    private JTable transactionTable;
    private DefaultTableModel tableModel;
    private List<Transaction> currentTransactions;
    
    private JTextField searchTitleField;
    private JComboBox<String> searchCategoryComboBox;
    private JDateChooser startDateChooser;
    private JDateChooser endDateChooser;
    private JComboBox<String> sortComboBox;
    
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
    
    public HistoryFrame(User user) {
        this.currentUser = user;
        this.transactionService = new TransactionService();
        this.searchService = new SearchService();
        this.sortService = new SortService();
        
        initializeUI();
        loadTransactions();
    }
    
    private void initializeUI() {
        setTitle("Riwayat Transaksi");
        setSize(1250, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout(0, 18));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        
        // Search panel
        JPanel searchCard = createSearchPanel();
        
        // Table panel
        JPanel tableCard = createTablePanel();
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));
        centerPanel.setBackground(BACKGROUND);
        centerPanel.add(searchCard, BorderLayout.NORTH);
        centerPanel.add(tableCard, BorderLayout.CENTER);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);
        
        JLabel titleLabel = new JLabel("📜 Riwayat Transaksi");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        
        JButton closeButton = createModernButton("Tutup", DANGER_COLOR, false);
        closeButton.addActionListener(e -> dispose());
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(closeButton, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createSearchPanel() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel headerLabel = new JLabel("🔍 Pencarian & Filter");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        headerLabel.setForeground(TEXT_PRIMARY);
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        card.add(headerLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // First row: Title and Category
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        row1.setBackground(CARD_BG);
        row1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(CARD_BG);
        JLabel titleLbl = new JLabel("Judul:");
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        titleLbl.setForeground(TEXT_PRIMARY);
        searchTitleField = new JTextField(18);
        searchTitleField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchTitleField.setPreferredSize(new Dimension(200, 35));
        searchTitleField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(5, 10, 5, 10)
        ));
        titlePanel.add(titleLbl);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        titlePanel.add(searchTitleField);
        
        JPanel categoryPanel = new JPanel();
        categoryPanel.setLayout(new BoxLayout(categoryPanel, BoxLayout.Y_AXIS));
        categoryPanel.setBackground(CARD_BG);
        JLabel categoryLbl = new JLabel("Kategori:");
        categoryLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        categoryLbl.setForeground(TEXT_PRIMARY);
        String[] categories = {"Semua", "Gaji", "Freelance", "Investasi", "Hadiah",
                              "Makanan", "Transportasi", "Hiburan", "Tagihan", 
                              "Belanja", "Kesehatan", "Pendidikan", "Lainnya"};
        searchCategoryComboBox = new JComboBox<>(categories);
        searchCategoryComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchCategoryComboBox.setPreferredSize(new Dimension(180, 35));
        searchCategoryComboBox.setBackground(Color.WHITE);
        categoryPanel.add(categoryLbl);
        categoryPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        categoryPanel.add(searchCategoryComboBox);
        
        row1.add(titlePanel);
        row1.add(categoryPanel);
        
        card.add(row1);
        card.add(Box.createRigidArea(new Dimension(0, 12)));
        
        // Second row: Date range and Sort
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        row2.setBackground(CARD_BG);
        row2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        
        JPanel startDatePanel = new JPanel();
        startDatePanel.setLayout(new BoxLayout(startDatePanel, BoxLayout.Y_AXIS));
        startDatePanel.setBackground(CARD_BG);
        JLabel startLbl = new JLabel("Dari Tanggal:");
        startLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        startLbl.setForeground(TEXT_PRIMARY);
        startDateChooser = new JDateChooser();
        startDateChooser.setPreferredSize(new Dimension(160, 35));
        startDateChooser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        startDatePanel.add(startLbl);
        startDatePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        startDatePanel.add(startDateChooser);
        
        JPanel endDatePanel = new JPanel();
        endDatePanel.setLayout(new BoxLayout(endDatePanel, BoxLayout.Y_AXIS));
        endDatePanel.setBackground(CARD_BG);
        JLabel endLbl = new JLabel("Sampai Tanggal:");
        endLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        endLbl.setForeground(TEXT_PRIMARY);
        endDateChooser = new JDateChooser();
        endDateChooser.setDate(new Date());
        endDateChooser.setPreferredSize(new Dimension(160, 35));
        endDateChooser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        endDatePanel.add(endLbl);
        endDatePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        endDatePanel.add(endDateChooser);
        
        JPanel sortPanel = new JPanel();
        sortPanel.setLayout(new BoxLayout(sortPanel, BoxLayout.Y_AXIS));
        sortPanel.setBackground(CARD_BG);
        JLabel sortLbl = new JLabel("Urutkan:");
        sortLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        sortLbl.setForeground(TEXT_PRIMARY);
        String[] sortOptions = {"Tanggal (Terbaru)", "Tanggal (Terlama)", 
                               "Jumlah (Tertinggi)", "Jumlah (Terendah)",
                               "Judul (A-Z)", "Judul (Z-A)"};
        sortComboBox = new JComboBox<>(sortOptions);
        sortComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sortComboBox.setPreferredSize(new Dimension(170, 35));
        sortComboBox.setBackground(Color.WHITE);
        sortPanel.add(sortLbl);
        sortPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        sortPanel.add(sortComboBox);
        
        row2.add(startDatePanel);
        row2.add(endDatePanel);
        row2.add(sortPanel);
        
        card.add(row2);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(CARD_BG);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        
        JButton clearButton = createModernButton("Bersihkan", Color.WHITE, true);
        JButton searchButton = createModernButton("🔍 Cari", PRIMARY_COLOR, false);
        
        clearButton.addActionListener(e -> clearFilters());
        searchButton.addActionListener(e -> performSearch());
        
        buttonPanel.add(clearButton);
        buttonPanel.add(searchButton);
        
        card.add(buttonPanel);
        
        return card;
    }
    
    private JPanel createTablePanel() {
        JPanel card = new JPanel(new BorderLayout(0, 15));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Header with count
        JLabel headerLabel = new JLabel("📊 Daftar Transaksi");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        headerLabel.setForeground(TEXT_PRIMARY);
        
        // Table
        String[] columns = {"ID", "Tanggal", "Judul", "Jenis", "Kategori", "Jumlah", "Deskripsi"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        transactionTable = new JTable(tableModel);
        transactionTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        transactionTable.setRowHeight(32);
        transactionTable.setShowGrid(false);
        transactionTable.setIntercellSpacing(new Dimension(0, 0));
        transactionTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        transactionTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        transactionTable.getTableHeader().setBackground(new Color(243, 244, 246));
        transactionTable.getTableHeader().setForeground(TEXT_PRIMARY);
        transactionTable.getTableHeader().setReorderingAllowed(false);
        transactionTable.setSelectionBackground(new Color(237, 233, 254));
        transactionTable.setSelectionForeground(TEXT_PRIMARY);
        
        // Hide ID column
        transactionTable.getColumnModel().getColumn(0).setMinWidth(0);
        transactionTable.getColumnModel().getColumn(0).setMaxWidth(0);
        transactionTable.getColumnModel().getColumn(0).setWidth(0);
        
        // Center align columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 1; i <= 5; i++) {
            transactionTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        JScrollPane scrollPane = new JScrollPane(transactionTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        
        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionPanel.setBackground(CARD_BG);
        
        JButton deleteButton = createModernButton("🗑 Hapus", DANGER_COLOR, false);
        deleteButton.addActionListener(e -> deleteSelectedTransaction());
        
        actionPanel.add(deleteButton);
        
        card.add(headerLabel, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        card.add(actionPanel, BorderLayout.SOUTH);
        
        return card;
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
        button.setForeground(isOutline ? TEXT_PRIMARY : Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(isOutline);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(130, 38));
        
        if (isOutline) {
            button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 2, true),
                new EmptyBorder(6, 16, 6, 16)
            ));
        } else {
            button.setBorder(new EmptyBorder(8, 18, 8, 18));
        }
        
        return button;
    }
    
    private void loadTransactions() {
        currentTransactions = transactionService.getAllTransactionsByUser(currentUser.getId());
        displayTransactions(currentTransactions);
    }
    
    private void displayTransactions(List<Transaction> transactions) {
        tableModel.setRowCount(0);
        
        for (Transaction t : transactions) {
            String type = t.getType().toString().equalsIgnoreCase("income") ? "Pemasukan" : "Pengeluaran";
            String category = mapCategoryToIndonesian(t.getCategory());
            
            tableModel.addRow(new Object[]{
                t.getId(),
                t.getDate().toString(),
                t.getTitle(),
                type,
                category,
                currencyFormat.format(t.getAmount()),
                t.getDescription() != null ? t.getDescription() : ""
            });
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
    
    private String mapCategoryToEnglish(String categoryId) {
        switch (categoryId) {
            case "Gaji": return "Salary";
            case "Freelance": return "Freelance";
            case "Investasi": return "Investment";
            case "Hadiah": return "Gift";
            case "Makanan": return "Food";
            case "Transportasi": return "Transport";
            case "Hiburan": return "Entertainment";
            case "Tagihan": return "Bills";
            case "Belanja": return "Shopping";
            case "Kesehatan": return "Health";
            case "Pendidikan": return "Education";
            default: return "Other";
        }
    }
    
    private void performSearch() {
        List<Transaction> allTransactions = transactionService.getAllTransactionsByUser(currentUser.getId());
        
        String title = searchTitleField.getText().trim();
        String category = (String) searchCategoryComboBox.getSelectedItem();
        
        LocalDate startDate = null;
        LocalDate endDate = null;
        
        if (startDateChooser.getDate() != null) {
            startDate = startDateChooser.getDate().toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();
        }
        
        if (endDateChooser.getDate() != null) {
            endDate = endDateChooser.getDate().toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();
        }
        
        // Map category to English for search
        String categoryEn = category.equals("Semua") ? null : mapCategoryToEnglish(category);
        
        List<Transaction> filtered = searchService.searchByCriteria(
            allTransactions,
            title.isEmpty() ? null : title,
            categoryEn,
            startDate,
            endDate
        );
        
        String sortOption = (String) sortComboBox.getSelectedItem();
        filtered = applySorting(filtered, sortOption);
        
        currentTransactions = filtered;
        displayTransactions(filtered);
    }
    
    private List<Transaction> applySorting(List<Transaction> transactions, String sortOption) {
        switch (sortOption) {
            case "Tanggal (Terbaru)":
                return sortService.sortByDate(transactions, SortService.SortOrder.DESCENDING);
            case "Tanggal (Terlama)":
                return sortService.sortByDate(transactions, SortService.SortOrder.ASCENDING);
            case "Jumlah (Tertinggi)":
                return sortService.sortByAmount(transactions, SortService.SortOrder.DESCENDING);
            case "Jumlah (Terendah)":
                return sortService.sortByAmount(transactions, SortService.SortOrder.ASCENDING);
            case "Judul (A-Z)":
                return sortService.sortByTitle(transactions, SortService.SortOrder.ASCENDING);
            case "Judul (Z-A)":
                return sortService.sortByTitle(transactions, SortService.SortOrder.DESCENDING);
            default:
                return transactions;
        }
    }
    
    private void clearFilters() {
        searchTitleField.setText("");
        searchCategoryComboBox.setSelectedIndex(0);
        startDateChooser.setDate(null);
        endDateChooser.setDate(new Date());
        sortComboBox.setSelectedIndex(0);
        loadTransactions();
    }
    
    private void deleteSelectedTransaction() {
        int selectedRow = transactionTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Silakan pilih transaksi yang ingin dihapus",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int transactionId = (int) tableModel.getValueAt(selectedRow, 0);
        String title = (String) tableModel.getValueAt(selectedRow, 2);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Apakah Anda yakin ingin menghapus: " + title + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = transactionService.deleteTransaction(transactionId);
            
            if (deleted) {
                JOptionPane.showMessageDialog(this, 
                    "Transaksi berhasil dihapus!",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
                performSearch();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Gagal menghapus transaksi",
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
