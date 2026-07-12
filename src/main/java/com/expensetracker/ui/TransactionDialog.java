package com.expensetracker.ui;

import com.expensetracker.model.Transaction;
import com.expensetracker.model.TransactionType;
import com.expensetracker.model.User;
import com.expensetracker.service.TransactionService;
import com.expensetracker.util.ValidationUtil;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

/**
 * Dialog modern untuk menambah/mengubah transaksi
 */
public class TransactionDialog extends JDialog {
    
    private final User currentUser;
    private final TransactionService transactionService;
    private final String transactionType;
    private boolean transactionSaved = false;
    
    private JTextField titleField;
    private JComboBox<String> categoryComboBox;
    private JTextField amountField;
    private JDateChooser dateChooser;
    private JTextArea descriptionArea;
    
    // Modern colors
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color PRIMARY_COLOR = new Color(79, 70, 229);
    private static final Color BACKGROUND = new Color(249, 250, 251);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);
    
    // Kategori dalam Bahasa Indonesia
    private static final String[] INCOME_CATEGORIES = {
        "Gaji", "Freelance", "Investasi", "Hadiah", "Lainnya"
    };
    
    private static final String[] EXPENSE_CATEGORIES = {
        "Makanan", "Transportasi", "Hiburan", "Tagihan", "Belanja", 
        "Kesehatan", "Pendidikan", "Lainnya"
    };
    
    public TransactionDialog(JFrame parent, User user, String type) {
        super(parent, "Tambah " + (type.equals("income") ? "Pemasukan" : "Pengeluaran"), true);
        this.currentUser = user;
        this.transactionType = type;
        this.transactionService = new TransactionService();
        
        initializeUI();
    }
    
    private void initializeUI() {
        setSize(550, 620);
        setLocationRelativeTo(getParent());
        setResizable(false);
        
        // Main panel with background
        JPanel mainPanel = new JPanel(new BorderLayout(0, 15));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        // Header with icon
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(BACKGROUND);
        
        String icon = transactionType.equals("income") ? "📈" : "📉";
        Color themeColor = transactionType.equals("income") ? SUCCESS_COLOR : DANGER_COLOR;
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel("Tambah " + 
            (transactionType.equals("income") ? "Pemasukan" : "Pengeluaran"));
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(iconLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        headerPanel.add(titleLabel);
        
        // Form card
        JPanel formCard = new JPanel();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setBackground(CARD_BG);
        formCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Title field
        formCard.add(createLabel("Judul *"));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        titleField = createTextField();
        formCard.add(titleField);
        formCard.add(Box.createRigidArea(new Dimension(0, 18)));
        
        // Category
        formCard.add(createLabel("Kategori *"));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        String[] categories = transactionType.equals("income") ? 
            INCOME_CATEGORIES : EXPENSE_CATEGORIES;
        categoryComboBox = new JComboBox<>(categories);
        categoryComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        categoryComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        categoryComboBox.setBackground(Color.WHITE);
        categoryComboBox.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1, true));
        formCard.add(categoryComboBox);
        formCard.add(Box.createRigidArea(new Dimension(0, 18)));
        
        // Amount
        formCard.add(createLabel("Jumlah (Rp) *"));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        amountField = createTextField();
        formCard.add(amountField);
        formCard.add(Box.createRigidArea(new Dimension(0, 18)));
        
        // Date
        formCard.add(createLabel("Tanggal *"));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        dateChooser = new JDateChooser();
        dateChooser.setDate(new Date());
        dateChooser.setMaxSelectableDate(new Date());
        dateChooser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateChooser.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        dateChooser.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1, true));
        formCard.add(dateChooser);
        formCard.add(Box.createRigidArea(new Dimension(0, 18)));
        
        // Description
        formCard.add(createLabel("Deskripsi (Opsional)"));
        formCard.add(Box.createRigidArea(new Dimension(0, 8)));
        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(8, 10, 8, 10)
        ));
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        scrollPane.setBorder(null);
        formCard.add(scrollPane);
        
        formCard.add(Box.createRigidArea(new Dimension(0, 12)));
        
        // Info label
        JLabel infoLabel = new JLabel("* Wajib diisi");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(TEXT_SECONDARY);
        infoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.add(infoLabel);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonPanel.setBackground(BACKGROUND);
        
        JButton cancelButton = createModernButton("Batal", Color.WHITE, TEXT_PRIMARY, true);
        JButton saveButton = createModernButton("Simpan", themeColor, Color.WHITE, false);
        
        cancelButton.addActionListener(e -> dispose());
        saveButton.addActionListener(e -> saveTransaction());
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formCard, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(TEXT_PRIMARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    
    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(10, 12, 10, 12)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        return field;
    }
    
    private JButton createModernButton(String text, Color bgColor, Color fgColor, boolean isOutline) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (!isOutline) {
                    Color color = bgColor;
                    if (getModel().isPressed()) {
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
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(isOutline);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(110, 42));
        
        if (isOutline) {
            button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 2, true),
                new EmptyBorder(8, 20, 8, 20)
            ));
        } else {
            button.setBorder(new EmptyBorder(10, 24, 10, 24));
        }
        
        return button;
    }
    
    private void saveTransaction() {
        try {
            String title = titleField.getText().trim();
            String category = (String) categoryComboBox.getSelectedItem();
            String amountStr = amountField.getText().trim();
            Date selectedDate = dateChooser.getDate();
            String description = descriptionArea.getText().trim();
            
            // Validation
            if (!ValidationUtil.isValidTitle(title)) {
                showError("Judul harus diisi (1-200 karakter)");
                titleField.requestFocusInWindow();
                return;
            }
            
            if (!ValidationUtil.isValidAmountFormat(amountStr)) {
                showError("Format jumlah tidak valid. Gunakan angka positif (max 2 desimal)");
                amountField.requestFocusInWindow();
                return;
            }
            
            double amount = Double.parseDouble(amountStr);
            
            if (selectedDate == null) {
                showError("Harap pilih tanggal");
                return;
            }
            
            LocalDate date = selectedDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
            
            if (!ValidationUtil.isValidDate(date)) {
                showError("Tanggal tidak boleh di masa depan");
                return;
            }
            
            if (!ValidationUtil.isValidDescription(description)) {
                showError("Deskripsi terlalu panjang (maksimal 1000 karakter)");
                descriptionArea.requestFocusInWindow();
                return;
            }
            
            // VALIDASI SALDO: BLOKIR pengeluaran jika saldo tidak cukup
            if (transactionType.equals("expense")) {
                double currentBalance = transactionService.getBalance(currentUser.getId());
                
                if (amount > currentBalance) {
                    // SALDO TIDAK CUKUP - BLOKIR TRANSAKSI
                    JOptionPane.showMessageDialog(this,
                        String.format(
                            "❌ TRANSAKSI DITOLAK!\n\n" +
                            "Saldo Anda tidak mencukupi untuk transaksi ini.\n\n" +
                            "Saldo tersedia    : Rp %,.0f\n" +
                            "Pengeluaran       : Rp %,.0f\n" +
                            "Kekurangan        : Rp %,.0f\n\n" +
                            "Silakan tambah pemasukan terlebih dahulu\n" +
                            "atau kurangi jumlah pengeluaran.",
                            currentBalance, amount, amount - currentBalance
                        ),
                        "Saldo Tidak Cukup",
                        JOptionPane.ERROR_MESSAGE
                    );
                    amountField.requestFocusInWindow();
                    return; // STOP - tidak lanjut menyimpan
                }
                
                // Warning untuk pengeluaran besar (> 80% saldo)
                if (amount > currentBalance * 0.8) {
                    int confirm = JOptionPane.showConfirmDialog(this,
                        String.format(
                            "⚠️ PERHATIAN: Pengeluaran Besar!\n\n" +
                            "Saldo saat ini         : Rp %,.0f\n" +
                            "Pengeluaran            : Rp %,.0f (%.0f%% dari saldo)\n" +
                            "Saldo setelah transaksi: Rp %,.0f\n\n" +
                            "Saldo Anda akan berkurang signifikan.\n" +
                            "Yakin ingin melanjutkan?",
                            currentBalance, amount, (amount/currentBalance)*100, currentBalance - amount
                        ),
                        "Konfirmasi Pengeluaran Besar",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                    );
                    
                    if (confirm != JOptionPane.YES_OPTION) {
                        return; // User membatalkan
                    }
                }
            }
            
            // Map kategori Indonesia ke English untuk database
            String categoryEn = mapCategoryToEnglish(category);
            
            // Create transaction
            Transaction transaction = new Transaction();
            transaction.setUserId(currentUser.getId());
            transaction.setTitle(title);
            transaction.setType(transactionType.equals("income") ? 
                TransactionType.INCOME : TransactionType.EXPENSE);
            transaction.setCategory(categoryEn);
            transaction.setAmount(amount);
            transaction.setDate(date);
            transaction.setDescription(description.isEmpty() ? null : description);
            
            int transactionId = transactionService.createTransaction(transaction);
            
            if (transactionId > 0) {
                transactionSaved = true;
                JOptionPane.showMessageDialog(this,
                    "Transaksi berhasil disimpan!",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                showError("Gagal menyimpan transaksi. Silakan coba lagi.");
            }
            
        } catch (NumberFormatException e) {
            showError("Format jumlah tidak valid");
            amountField.requestFocusInWindow();
        } catch (Exception e) {
            showError("Kesalahan saat menyimpan: " + e.getMessage());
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
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
            message,
            "Kesalahan Validasi",
            JOptionPane.ERROR_MESSAGE);
    }
    
    public boolean isTransactionSaved() {
        return transactionSaved;
    }
}
