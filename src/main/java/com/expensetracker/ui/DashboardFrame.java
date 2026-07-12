package com.expensetracker.ui;

import com.expensetracker.model.User;
import com.expensetracker.model.Transaction;
import com.expensetracker.service.AuthenticationService;
import com.expensetracker.service.TransactionService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * Dashboard utama dengan desain modern - menampilkan ringkasan keuangan
 */
public class DashboardFrame extends JFrame {
    
    private final User currentUser;
    private final AuthenticationService authService;
    private final TransactionService transactionService;
    
    private JLabel balanceLabel;
    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel transactionCountLabel;
    private JTable recentTransactionsTable;
    
    private final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    
    // Modern color scheme
    private static final Color PRIMARY_COLOR = new Color(79, 70, 229);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color WARNING_COLOR = new Color(234, 179, 8);
    private static final Color INFO_COLOR = new Color(14, 165, 233);
    private static final Color PURPLE_COLOR = new Color(168, 85, 247);
    private static final Color BACKGROUND = new Color(249, 250, 251);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);
    
    public DashboardFrame(User user, AuthenticationService authService) {
        this.currentUser = user;
        this.authService = authService;
        this.transactionService = new TransactionService();
        
        initializeUI();
        loadDashboardData();
    }
    
    private void initializeUI() {
        setTitle("Smart Expense Tracker - Dashboard");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main panel with background color
        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        
        // Summary cards
        JPanel summaryPanel = createSummaryPanel();
        
        // Content (recent transactions)
        JPanel contentPanel = createContentPanel();
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(summaryPanel, BorderLayout.CENTER);
        mainPanel.add(contentPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        // Left side - Title
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(BACKGROUND);
        
        JLabel titleLabel = new JLabel("📊 Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        
        JLabel userLabel = new JLabel("Selamat datang, " + currentUser.getUsername() + "!");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(TEXT_SECONDARY);
        
        leftPanel.add(titleLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(userLabel);
        
        // Right side - Buttons
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setBackground(BACKGROUND);
        
        JButton refreshButton = createModernButton("🔄 Perbarui", INFO_COLOR, false);
        JButton logoutButton = createModernButton("Keluar", DANGER_COLOR, true);
        
        refreshButton.addActionListener(e -> refreshDashboard());
        logoutButton.addActionListener(e -> logout());
        
        rightPanel.add(refreshButton);
        rightPanel.add(logoutButton);
        
        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(rightPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 18, 0));
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(10, 0, 20, 0));
        
        // Balance card
        JPanel balanceCard = createModernCard("💰 Saldo Total", "Rp 0", INFO_COLOR);
        
        // Income card
        JPanel incomeCard = createModernCard("📈 Total Pemasukan", "Rp 0", SUCCESS_COLOR);
        
        // Expense card
        JPanel expenseCard = createModernCard("📉 Total Pengeluaran", "Rp 0", DANGER_COLOR);
        
        // Transaction count card
        JPanel countCard = createModernCard("📝 Jumlah Transaksi", "0", PURPLE_COLOR);
        
        panel.add(balanceCard);
        panel.add(incomeCard);
        panel.add(expenseCard);
        panel.add(countCard);
        
        return panel;
    }
    
    private JPanel createModernCard(String title, String value, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Shadow effect
                g2d.setColor(new Color(0, 0, 0, 15));
                g2d.fillRoundRect(2, 4, getWidth() - 2, getHeight() - 2, 12, 12);
                g2d.fillRoundRect(4, 6, getWidth() - 4, getHeight() - 4, 12, 12);
                
                // Gradient background
                GradientPaint gp = new GradientPaint(
                    0, 0, CARD_BG,
                    0, getHeight(), new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 15)
                );
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                // Left accent bar with gradient
                GradientPaint accentGp = new GradientPaint(
                    0, 0, accentColor,
                    0, getHeight(), accentColor.darker()
                );
                g2d.setPaint(accentGp);
                g2d.fillRoundRect(0, 0, 6, getHeight(), 12, 12);
                
                // Top shine effect
                g2d.setColor(new Color(255, 255, 255, 40));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight() / 2, 12, 12);
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(20, 25, 20, 20));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBorder(new EmptyBorder(18, 23, 22, 22)); // Slight lift effect
                card.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBorder(new EmptyBorder(20, 25, 20, 20));
                card.repaint();
            }
        });
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(TEXT_SECONDARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(TEXT_PRIMARY);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Store label reference based on title
        if (title.contains("Saldo")) {
            balanceLabel = valueLabel;
        } else if (title.contains("Pemasukan")) {
            incomeLabel = valueLabel;
        } else if (title.contains("Pengeluaran")) {
            expenseLabel = valueLabel;
        } else if (title.contains("Jumlah")) {
            transactionCountLabel = valueLabel;
        }
        
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        contentPanel.add(valueLabel);
        
        card.add(contentPanel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(BACKGROUND);
        
        // Card for recent transactions
        JPanel card = new JPanel(new BorderLayout(0, 15));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Header
        JLabel headerLabel = new JLabel("📋 Transaksi Terbaru");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerLabel.setForeground(TEXT_PRIMARY);
        
        // Table
        String[] columns = {"Tanggal", "Judul", "Jenis", "Kategori", "Jumlah"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        recentTransactionsTable = new JTable(tableModel);
        recentTransactionsTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        recentTransactionsTable.setRowHeight(35);
        recentTransactionsTable.setShowGrid(false);
        recentTransactionsTable.setIntercellSpacing(new Dimension(0, 0));
        recentTransactionsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        recentTransactionsTable.getTableHeader().setBackground(new Color(243, 244, 246));
        recentTransactionsTable.getTableHeader().setForeground(TEXT_PRIMARY);
        recentTransactionsTable.getTableHeader().setReorderingAllowed(false);
        recentTransactionsTable.setSelectionBackground(new Color(237, 233, 254));
        recentTransactionsTable.setSelectionForeground(TEXT_PRIMARY);
        
        // Center align columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < 5; i++) {
            recentTransactionsTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        JScrollPane scrollPane = new JScrollPane(recentTransactionsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        scrollPane.setPreferredSize(new Dimension(0, 220));
        
        // Action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        buttonPanel.setBackground(CARD_BG);
        
        JButton addIncomeButton = createModernButton("➕ Tambah Pemasukan", SUCCESS_COLOR, false);
        JButton addExpenseButton = createModernButton("➖ Tambah Pengeluaran", DANGER_COLOR, false);
        JButton viewAllButton = createModernButton("📊 Lihat Semua Transaksi", PRIMARY_COLOR, false);
        JButton reportsButton = createModernButton("📈 Laporan", INFO_COLOR, false);
        
        addIncomeButton.addActionListener(e -> openTransactionDialog("income"));
        addExpenseButton.addActionListener(e -> openTransactionDialog("expense"));
        viewAllButton.addActionListener(e -> openHistoryFrame());
        reportsButton.addActionListener(e -> openReportFrame());
        
        buttonPanel.add(addIncomeButton);
        buttonPanel.add(addExpenseButton);
        buttonPanel.add(viewAllButton);
        buttonPanel.add(reportsButton);
        
        card.add(headerLabel, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        card.add(buttonPanel, BorderLayout.SOUTH);
        
        panel.add(card, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton createModernButton(String text, Color bgColor, boolean isOutline) {
        JButton button = new JButton(text) {
            private boolean isHovered = false;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (isOutline) {
                    // Outline button with hover effect
                    if (getModel().isPressed()) {
                        g2d.setColor(new Color(bgColor.getRed(), bgColor.getGreen(), bgColor.getBlue(), 30));
                        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    } else if (isHovered) {
                        g2d.setColor(new Color(bgColor.getRed(), bgColor.getGreen(), bgColor.getBlue(), 15));
                        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    }
                } else {
                    // Shadow effect
                    if (!getModel().isPressed()) {
                        g2d.setColor(new Color(0, 0, 0, 20));
                        g2d.fillRoundRect(2, 4, getWidth() - 2, getHeight() - 2, 10, 10);
                    }
                    
                    // Solid button with gradient
                    Color color1, color2;
                    if (!isEnabled()) {
                        color1 = new Color(156, 163, 175);
                        color2 = color1.darker();
                    } else if (getModel().isPressed()) {
                        color1 = bgColor.darker();
                        color2 = bgColor.darker().darker();
                    } else if (isHovered) {
                        color1 = bgColor.brighter();
                        color2 = bgColor;
                    } else {
                        color1 = bgColor;
                        color2 = bgColor.darker();
                    }
                    
                    GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                    g2d.setPaint(gp);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    
                    // Shine effect
                    g2d.setColor(new Color(255, 255, 255, 30));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight() / 2, 10, 10);
                }
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                try {
                    java.lang.reflect.Field field = button.getClass().getDeclaredField("isHovered");
                    field.setAccessible(true);
                    field.set(button, true);
                } catch (Exception e) {}
                button.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                try {
                    java.lang.reflect.Field field = button.getClass().getDeclaredField("isHovered");
                    field.setAccessible(true);
                    field.set(button, false);
                } catch (Exception e) {}
                button.repaint();
            }
        });
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(isOutline ? bgColor : Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(isOutline);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 40));
        
        if (isOutline) {
            button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bgColor, 2, true),
                new EmptyBorder(6, 16, 6, 16)
            ));
        } else {
            button.setBorder(new EmptyBorder(9, 20, 9, 20));
        }
        
        return button;
    }
    
    private void loadDashboardData() {
        // Load financial data
        double balance = transactionService.getBalance(currentUser.getId());
        double income = transactionService.getTotalIncome(currentUser.getId());
        double expense = transactionService.getTotalExpense(currentUser.getId());
        int count = transactionService.getTransactionCount(currentUser.getId());
        
        // Update summary cards
        balanceLabel.setText(currencyFormat.format(balance));
        incomeLabel.setText(currencyFormat.format(income));
        expenseLabel.setText(currencyFormat.format(expense));
        transactionCountLabel.setText(String.valueOf(count));
        
        // Load recent transactions
        loadRecentTransactions();
    }
    
    private void loadRecentTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactionsByUser(currentUser.getId());
        
        DefaultTableModel model = (DefaultTableModel) recentTransactionsTable.getModel();
        model.setRowCount(0);
        
        // Show only last 10 transactions
        int limit = Math.min(10, transactions.size());
        for (int i = 0; i < limit; i++) {
            Transaction t = transactions.get(i);
            String type = t.getType().toString().equalsIgnoreCase("income") ? "Pemasukan" : "Pengeluaran";
            model.addRow(new Object[]{
                t.getDate().toString(),
                t.getTitle(),
                type,
                t.getCategory(),
                currencyFormat.format(t.getAmount())
            });
        }
    }
    
    private void refreshDashboard() {
        loadDashboardData();
        JOptionPane.showMessageDialog(this, "Dashboard berhasil diperbarui!", 
            "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void openTransactionDialog(String type) {
        TransactionDialog dialog = new TransactionDialog(this, currentUser, type);
        dialog.setVisible(true);
        
        // Refresh dashboard after dialog closes
        if (dialog.isTransactionSaved()) {
            refreshDashboard();
        }
    }
    
    private void openHistoryFrame() {
        HistoryFrame historyFrame = new HistoryFrame(currentUser);
        historyFrame.setVisible(true);
    }
    
    private void openReportFrame() {
        ReportFrame reportFrame = new ReportFrame(currentUser);
        reportFrame.setVisible(true);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Apakah Anda yakin ingin keluar?",
            "Konfirmasi Keluar",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            authService.logout();
            dispose();
            
            SwingUtilities.invokeLater(() -> {
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
            });
        }
    }
}
