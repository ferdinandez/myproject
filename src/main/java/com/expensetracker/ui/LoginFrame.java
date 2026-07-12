package com.expensetracker.ui;

import com.expensetracker.model.User;
import com.expensetracker.service.AuthenticationService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Layar login untuk Smart Expense Tracker dengan desain modern
 */
public class LoginFrame extends JFrame {
    
    private final AuthenticationService authService;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel messageLabel;
    
    // Modern color scheme
    private static final Color PRIMARY_COLOR = new Color(79, 70, 229); // Indigo
    private static final Color PRIMARY_HOVER = new Color(99, 90, 249);
    private static final Color PRIMARY_PRESSED = new Color(67, 56, 202);
    private static final Color BACKGROUND = new Color(249, 250, 251);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color ERROR_COLOR = new Color(239, 68, 68);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);
    
    public LoginFrame() {
        this.authService = new AuthenticationService();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Smart Expense Tracker - Masuk");
        setSize(480, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main panel with animated gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Multi-stop gradient for more depth
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(237, 233, 254); // Light purple
                Color color2 = new Color(219, 234, 254); // Light blue
                Color color3 = new Color(254, 242, 242); // Light pink
                
                GradientPaint gp1 = new GradientPaint(0, 0, color1, w, 0, color2);
                g2d.setPaint(gp1);
                g2d.fillRect(0, 0, w, h / 2);
                
                GradientPaint gp2 = new GradientPaint(0, h / 2, color2, w, h, color3);
                g2d.setPaint(gp2);
                g2d.fillRect(0, h / 2, w, h / 2);
                
                // Add subtle pattern
                g2d.setColor(new Color(255, 255, 255, 15));
                for (int i = 0; i < w; i += 40) {
                    for (int j = 0; j < h; j += 40) {
                        g2d.fillOval(i, j, 6, 6);
                    }
                }
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        
        // Card panel with shadow
        JPanel cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Multiple shadow layers for depth
                g2d.setColor(new Color(0, 0, 0, 8));
                g2d.fillRoundRect(5, 8, getWidth() - 5, getHeight() - 5, 16, 16);
                g2d.fillRoundRect(3, 6, getWidth() - 3, getHeight() - 3, 16, 16);
                g2d.fillRoundRect(1, 4, getWidth() - 1, getHeight() - 1, 16, 16);
                
                // Card background
                g2d.setColor(CARD_BG);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                
                // Shine effect
                g2d.setColor(new Color(255, 255, 255, 60));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight() / 3, 16, 16);
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(new EmptyBorder(45, 55, 45, 55));
        
        // Icon/Logo
        JLabel iconLabel = new JLabel("💰");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(iconLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Title
        JLabel titleLabel = new JLabel("Smart Expense Tracker");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(titleLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        JLabel subtitleLabel = new JLabel("Kelola keuangan Anda dengan mudah");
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
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Message label
        messageLabel = new JLabel(" ");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        messageLabel.setForeground(ERROR_COLOR);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(messageLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Login button with modern styling
        loginButton = new JButton("Masuk") {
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
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        loginButton.setForeground(Color.WHITE);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(e -> performLogin());
        cardPanel.add(loginButton);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 22)));
        
        // Info label
        JLabel infoLabel = new JLabel("<html><center>Default: <b>admin</b> / <b>admin123</b></center></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        infoLabel.setForeground(TEXT_SECONDARY);
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(infoLabel);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Register button
        JButton registerButton = new JButton("Belum punya akun? Daftar di sini") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isRollover()) {
                    g2d.setColor(new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 20));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                }
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        registerButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        registerButton.setForeground(PRIMARY_COLOR);
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setContentAreaFilled(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> openRegisterFrame());
        cardPanel.add(registerButton);
        
        // Add Enter key support
        KeyAdapter enterKeyListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        };
        
        usernameField.addKeyListener(enterKeyListener);
        passwordField.addKeyListener(enterKeyListener);
        
        mainPanel.add(cardPanel);
        add(mainPanel);
        
        // Focus on username field
        SwingUtilities.invokeLater(() -> usernameField.requestFocusInWindow());
    }
    
    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty()) {
            showMessage("Harap masukkan nama pengguna", true);
            usernameField.requestFocusInWindow();
            return;
        }
        
        if (password.isEmpty()) {
            showMessage("Harap masukkan kata sandi", true);
            passwordField.requestFocusInWindow();
            return;
        }
        
        // Disable button during login
        loginButton.setEnabled(false);
        loginButton.setText("Sedang masuk...");
        messageLabel.setText(" ");
        
        // Perform login in background thread
        SwingWorker<User, Void> worker = new SwingWorker<User, Void>() {
            @Override
            protected User doInBackground() throws Exception {
                return authService.login(username, password);
            }
            
            @Override
            protected void done() {
                try {
                    User user = get();
                    if (user != null) {
                        // Login successful
                        showMessage("Berhasil! Membuka dashboard...", false);
                        Timer timer = new Timer(500, e -> {
                            openDashboard(user);
                            dispose();
                        });
                        timer.setRepeats(false);
                        timer.start();
                    } else {
                        // Check for account lockout
                        long lockoutTime = authService.getRemainingLockoutTime(username);
                        if (lockoutTime > 0) {
                            showMessage("Akun terkunci selama " + lockoutTime + " menit", true);
                        } else {
                            showMessage("Nama pengguna atau kata sandi salah", true);
                        }
                        passwordField.setText("");
                        passwordField.requestFocusInWindow();
                    }
                } catch (Exception e) {
                    showMessage("Kesalahan: " + e.getMessage(), true);
                } finally {
                    loginButton.setEnabled(true);
                    loginButton.setText("Masuk");
                }
            }
        };
        
        worker.execute();
    }
    
    private void showMessage(String message, boolean isError) {
        messageLabel.setText(message);
        messageLabel.setForeground(isError ? ERROR_COLOR : SUCCESS_COLOR);
    }
    
    private void openDashboard(User user) {
        SwingUtilities.invokeLater(() -> {
            DashboardFrame dashboard = new DashboardFrame(user, authService);
            dashboard.setVisible(true);
        });
    }
    
    private void openRegisterFrame() {
        SwingUtilities.invokeLater(() -> {
            RegisterFrame registerFrame = new RegisterFrame();
            registerFrame.setVisible(true);
            dispose();
        });
    }
}
