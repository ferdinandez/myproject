package com.expensetracker.ui;

import com.expensetracker.model.User;
import com.expensetracker.service.AuthenticationService;
import com.expensetracker.util.ValidationUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Frame untuk registrasi akun baru
 */
public class RegisterFrame extends JFrame {
    
    private final AuthenticationService authService;
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton registerButton;
    private JButton backToLoginButton;
    private JLabel messageLabel;
    
    // Modern color scheme
    private static final Color PRIMARY_COLOR = new Color(79, 70, 229);
    private static final Color PRIMARY_HOVER = new Color(99, 90, 249);
    private static final Color PRIMARY_PRESSED = new Color(67, 56, 202);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color BACKGROUND = new Color(249, 250, 251);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color ERROR_COLOR = new Color(239, 68, 68);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);
    
    public RegisterFrame() {
        this.authService = new AuthenticationService();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Smart Expense Tracker - Daftar Akun Baru");
        setSize(480, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(
                    0, 0, BACKGROUND,
                    0, getHeight(), new Color(237, 233, 254)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        
        // Card panel
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBackground(CARD_BG);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(45, 55, 45, 55)
        ));
        
        // Icon
        JLabel iconLabel = new JLabel("👤");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(iconLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Title
        JLabel titleLabel = new JLabel("Buat Akun Baru");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(titleLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        JLabel subtitleLabel = new JLabel("Daftar untuk mulai mengelola keuangan");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(subtitleLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 40)));
        
        // Username field
        JLabel usernameLabel = new JLabel("Nama Pengguna");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        usernameLabel.setForeground(TEXT_PRIMARY);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardPanel.add(usernameLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        usernameField = new JTextField();
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(12, 14, 12, 14)
        ));
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        cardPanel.add(usernameField);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Password field
        JLabel passwordLabel = new JLabel("Kata Sandi");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        passwordLabel.setForeground(TEXT_PRIMARY);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardPanel.add(passwordLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(12, 14, 12, 14)
        ));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        cardPanel.add(passwordField);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Confirm Password field
        JLabel confirmPasswordLabel = new JLabel("Konfirmasi Kata Sandi");
        confirmPasswordLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        confirmPasswordLabel.setForeground(TEXT_PRIMARY);
        confirmPasswordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardPanel.add(confirmPasswordLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        confirmPasswordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(12, 14, 12, 14)
        ));
        confirmPasswordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        cardPanel.add(confirmPasswordField);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Message label
        messageLabel = new JLabel(" ");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        messageLabel.setForeground(ERROR_COLOR);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(messageLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Register button
        registerButton = new JButton("Daftar Sekarang") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color bgColor;
                if (!isEnabled()) {
                    bgColor = new Color(156, 163, 175);
                } else if (getModel().isPressed()) {
                    bgColor = PRIMARY_PRESSED;
                } else if (getModel().isRollover()) {
                    bgColor = PRIMARY_HOVER;
                } else {
                    bgColor = PRIMARY_COLOR;
                }
                
                g2d.setColor(bgColor);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2d.dispose();
                
                super.paintComponent(g);
            }
        };
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        registerButton.setForeground(Color.WHITE);
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setContentAreaFilled(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> performRegister());
        cardPanel.add(registerButton);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Back to login button
        backToLoginButton = new JButton("Kembali ke Login") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isRollover()) {
                    g2d.setColor(new Color(TEXT_SECONDARY.getRed(), TEXT_SECONDARY.getGreen(), TEXT_SECONDARY.getBlue(), 20));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                }
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        backToLoginButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        backToLoginButton.setForeground(TEXT_SECONDARY);
        backToLoginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backToLoginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        backToLoginButton.setFocusPainted(false);
        backToLoginButton.setBorderPainted(false);
        backToLoginButton.setContentAreaFilled(false);
        backToLoginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backToLoginButton.addActionListener(e -> backToLogin());
        cardPanel.add(backToLoginButton);
        
        // Add Enter key support
        KeyAdapter enterKeyListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performRegister();
                }
            }
        };
        
        usernameField.addKeyListener(enterKeyListener);
        passwordField.addKeyListener(enterKeyListener);
        confirmPasswordField.addKeyListener(enterKeyListener);
        
        mainPanel.add(cardPanel);
        add(mainPanel);
        
        // Focus on username field
        SwingUtilities.invokeLater(() -> usernameField.requestFocusInWindow());
    }
    
    private void performRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        // Validation
        if (username.isEmpty()) {
            showMessage("Nama pengguna harus diisi", true);
            usernameField.requestFocusInWindow();
            return;
        }
        
        if (username.length() < 3) {
            showMessage("Nama pengguna minimal 3 karakter", true);
            usernameField.requestFocusInWindow();
            return;
        }
        
        if (username.length() > 50) {
            showMessage("Nama pengguna maksimal 50 karakter", true);
            usernameField.requestFocusInWindow();
            return;
        }
        
        if (password.isEmpty()) {
            showMessage("Kata sandi harus diisi", true);
            passwordField.requestFocusInWindow();
            return;
        }
        
        if (password.length() < 6) {
            showMessage("Kata sandi minimal 6 karakter", true);
            passwordField.requestFocusInWindow();
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            showMessage("Konfirmasi kata sandi tidak sama", true);
            confirmPasswordField.requestFocusInWindow();
            return;
        }
        
        // Disable button during registration
        registerButton.setEnabled(false);
        registerButton.setText("Sedang mendaftar...");
        messageLabel.setText(" ");
        
        // Perform registration in background
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return authService.register(username, password);
            }
            
            @Override
            protected void done() {
                try {
                    Boolean success = get();
                    if (success) {
                        // Registration successful
                        showMessage("Pendaftaran berhasil! Silakan login.", false);
                        Timer timer = new Timer(1500, e -> {
                            backToLogin();
                        });
                        timer.setRepeats(false);
                        timer.start();
                    } else {
                        showMessage("Nama pengguna sudah digunakan", true);
                        usernameField.requestFocusInWindow();
                    }
                } catch (Exception e) {
                    showMessage("Kesalahan: " + e.getMessage(), true);
                } finally {
                    registerButton.setEnabled(true);
                    registerButton.setText("Daftar Sekarang");
                }
            }
        };
        
        worker.execute();
    }
    
    private void showMessage(String message, boolean isError) {
        messageLabel.setText(message);
        messageLabel.setForeground(isError ? ERROR_COLOR : SUCCESS_COLOR);
    }
    
    private void backToLogin() {
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
            dispose();
        });
    }
}