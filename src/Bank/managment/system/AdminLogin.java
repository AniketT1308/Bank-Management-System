package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLogin extends JFrame implements ActionListener {

    // ============================================================
    // COLORS
    // ============================================================

    private final Color DARK_GREEN = new Color(15, 42, 29);
    private final Color GREEN = new Color(22, 101, 70);
    private final Color LIGHT_GREEN = new Color(232, 245, 239);
    private final Color GOLD = new Color(197, 160, 89);

    private final Color WHITE = Color.WHITE;
    private final Color BACKGROUND = new Color(245, 247, 249);
    private final Color TEXT = new Color(35, 43, 48);
    private final Color MUTED = new Color(110, 120, 125);
    private final Color BORDER = new Color(215, 220, 223);
    private final Color RED = new Color(190, 55, 55);

    // ============================================================
    // COMPONENTS
    // ============================================================

    private JTextField username;
    private JPasswordField password;

    private JButton login;
    private JButton clear;
    private JButton showPassword;

    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public AdminLogin() {

        setTitle(
                "Bank Management System - Admin Login"
        );

        setSize(
                1000,
                620
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(false);

        setLayout(
                new BorderLayout()
        );

        // ========================================================
        // LEFT BRANDING PANEL
        // ========================================================

        JPanel leftPanel =
                createBrandingPanel();

        add(
                leftPanel,
                BorderLayout.WEST
        );

        // ========================================================
        // RIGHT LOGIN PANEL
        // ========================================================

        JPanel rightPanel =
                createLoginPanel();

        add(
                rightPanel,
                BorderLayout.CENTER
        );

        setVisible(true);
    }

    // ============================================================
    // BRANDING PANEL
    // ============================================================

    private JPanel createBrandingPanel() {

        JPanel panel =
                new JPanel();

        panel.setPreferredSize(
                new Dimension(
                        430,
                        620
                )
        );

        panel.setBackground(
                DARK_GREEN
        );

        panel.setLayout(
                new BorderLayout()
        );

        // ========================================================
        // TOP BRAND
        // ========================================================

        JPanel top =
                new JPanel();

        top.setBackground(
                DARK_GREEN
        );

        top.setLayout(
                new BoxLayout(
                        top,
                        BoxLayout.Y_AXIS
                )
        );

        top.setBorder(
                BorderFactory.createEmptyBorder(
                        50,
                        45,
                        20,
                        30
                )
        );

        JLabel bankIcon =
                new JLabel("🏦");

        bankIcon.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        60
                )
        );

        bankIcon.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel bankName =
                new JLabel(
                        "BANK MANAGEMENT"
                );

        bankName.setForeground(
                WHITE
        );

        bankName.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        bankName.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel system =
                new JLabel(
                        "SYSTEM"
                );

        system.setForeground(
                GOLD
        );

        system.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        system.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        top.add(bankIcon);

        top.add(
                Box.createVerticalStrut(15)
        );

        top.add(bankName);

        top.add(
                Box.createVerticalStrut(5)
        );

        top.add(system);

        panel.add(
                top,
                BorderLayout.NORTH
        );

        // ========================================================
        // CENTER MESSAGE
        // ========================================================

        JPanel center =
                new JPanel();

        center.setBackground(
                DARK_GREEN
        );

        center.setLayout(
                new BoxLayout(
                        center,
                        BoxLayout.Y_AXIS
                )
        );

        center.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        45,
                        20,
                        30
                )
        );

        JLabel welcome =
                new JLabel(
                        "<html>" +
                        "Welcome to<br>" +
                        "<b>Administrator Portal</b>" +
                        "</html>"
                );

        welcome.setForeground(
                WHITE
        );

        welcome.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        27
                )
        );

        welcome.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel description =
                new JLabel(
                        "<html>" +
                        "Manage customer accounts, transactions,<br>" +
                        "deposits, withdrawals and account status<br>" +
                        "from one secure dashboard." +
                        "</html>"
                );

        description.setForeground(
                new Color(
                        190,
                        205,
                        197
                )
        );

        description.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        description.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        center.add(
                welcome
        );

        center.add(
                Box.createVerticalStrut(
                        20
                )
        );

        center.add(
                description
        );

        center.add(
                Box.createVerticalStrut(
                        35
                )
        );

        // Security message

        JPanel security =
                new JPanel(
                        new BorderLayout()
                );

        security.setBackground(
                new Color(
                        24,
                        65,
                        45
                )
        );

        security.setMaximumSize(
                new Dimension(
                        340,
                        75
                )
        );

        security.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(
                                        50,
                                        95,
                                        70
                                ),
                                1,
                                true
                        ),
                        BorderFactory.createEmptyBorder(
                                12,
                                15,
                                12,
                                15
                        )
                )
        );

        JLabel lock =
                new JLabel(
                        "🔐"
                );

        lock.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        25
                )
        );

        JLabel secureText =
                new JLabel(
                        "<html>" +
                        "<b>Secure Administrator Access</b><br>" +
                        "<font color='#B8C9C0'>"
                        + "Authorized personnel only"
                        + "</font>" +
                        "</html>"
                );

        secureText.setForeground(
                WHITE
        );

        secureText.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        security.add(
                lock,
                BorderLayout.WEST
        );

        security.add(
                secureText,
                BorderLayout.CENTER
        );

        center.add(
                security
        );

        panel.add(
                center,
                BorderLayout.CENTER
        );

        // ========================================================
        // FOOTER
        // ========================================================

        JLabel footer =
                new JLabel(
                        "© 2026 Bank Management System"
                );

        footer.setForeground(
                new Color(
                        135,
                        155,
                        145
                )
        );

        footer.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        footer.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        45,
                        25,
                        0
                )
        );

        panel.add(
                footer,
                BorderLayout.SOUTH
        );

        return panel;
    }

    // ============================================================
    // LOGIN PANEL
    // ============================================================

    private JPanel createLoginPanel() {

        JPanel background =
                new JPanel(
                        new GridBagLayout()
                );

        background.setBackground(
                BACKGROUND
        );

        // ========================================================
        // LOGIN CARD
        // ========================================================

        JPanel card =
                new JPanel();

        card.setPreferredSize(
                new Dimension(
                        450,
                        460
                )
        );

        card.setBackground(
                WHITE
        );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(

                        new LineBorder(
                                new Color(
                                        225,
                                        228,
                                        230
                                ),
                                1,
                                true
                        ),

                        BorderFactory.createEmptyBorder(
                                40,
                                45,
                                35,
                                45
                        )
                )
        );

        // ========================================================
        // LOGIN TITLE
        // ========================================================

        JLabel title =
                new JLabel(
                        "Admin Login"
                );

        title.setForeground(
                TEXT
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel subtitle =
                new JLabel(
                        "Sign in to access the admin dashboard"
                );

        subtitle.setForeground(
                MUTED
        );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        subtitle.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(title);

        card.add(
                Box.createVerticalStrut(
                        7
                )
        );

        card.add(subtitle);

        card.add(
                Box.createVerticalStrut(
                        35
                )
        );

        // ========================================================
        // USERNAME LABEL
        // ========================================================

        JLabel usernameLabel =
                new JLabel(
                        "Username"
                );

        usernameLabel.setForeground(
                TEXT
        );

        usernameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        usernameLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(
                usernameLabel
        );

        card.add(
                Box.createVerticalStrut(
                        8
                )
        );

        // ========================================================
        // USERNAME FIELD
        // ========================================================

        username =
                createTextField();

        username.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(
                username
        );

        card.add(
                Box.createVerticalStrut(
                        20
                )
        );

        // ========================================================
        // PASSWORD LABEL
        // ========================================================

        JLabel passwordLabel =
                new JLabel(
                        "Password"
                );

        passwordLabel.setForeground(
                TEXT
        );

        passwordLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        passwordLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(
                passwordLabel
        );

        card.add(
                Box.createVerticalStrut(
                        8
                )
        );

        // ========================================================
        // PASSWORD PANEL
        // ========================================================

        JPanel passwordPanel =
                new JPanel(
                        new BorderLayout()
                );

        passwordPanel.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        passwordPanel.setBackground(
                WHITE
        );

        passwordPanel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        password =
                new JPasswordField();

        password.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        password.setBorder(
                BorderFactory.createEmptyBorder(
                        8,
                        12,
                        8,
                        5
                )
        );

        passwordPanel.setBorder(
                new LineBorder(
                        BORDER,
                        1,
                        true
                )
        );

        passwordPanel.add(
                password,
                BorderLayout.CENTER
        );

        // ========================================================
        // SHOW PASSWORD BUTTON
        // ========================================================

        showPassword =
                new JButton(
                        "Show"
                );

        showPassword.setForeground(
                GREEN
        );

        showPassword.setBackground(
                WHITE
        );

        showPassword.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        showPassword.setFocusPainted(
                false
        );

        showPassword.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        10,
                        5,
                        10
                )
        );

        showPassword.addActionListener(
                e -> togglePassword()
        );

        passwordPanel.add(
                showPassword,
                BorderLayout.EAST
        );

        card.add(
                passwordPanel
        );

        card.add(
                Box.createVerticalStrut(
                        30
                )
        );

        // ========================================================
        // LOGIN BUTTON
        // ========================================================

        login =
                new JButton(
                        "LOGIN"
                );

        login.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );

        login.setBackground(
                GREEN
        );

        login.setForeground(
                WHITE
        );

        login.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        login.setFocusPainted(
                false
        );

        login.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        20,
                        10,
                        20
                )
        );

        login.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        login.addActionListener(
                this
        );

        card.add(
                login
        );

        card.add(
                Box.createVerticalStrut(
                        12
                )
        );

        // ========================================================
        // CLEAR BUTTON
        // ========================================================

        clear =
                new JButton(
                        "CLEAR"
                );

        clear.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        40
                )
        );

        clear.setBackground(
                WHITE
        );

        clear.setForeground(
                MUTED
        );

        clear.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        clear.setFocusPainted(
                false
        );

        clear.setBorder(
                new LineBorder(
                        BORDER,
                        1,
                        true
                )
        );

        clear.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        clear.addActionListener(
                this
        );

        card.add(
                clear
        );

        card.add(
                Box.createVerticalStrut(
                        20
                )
        );

        // ========================================================
        // SECURITY TEXT
        // ========================================================

        JLabel security =
                new JLabel(
                        "🔒  Your administrator credentials are secure"
                );

        security.setForeground(
                MUTED
        );

        security.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        security.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        card.add(
                security
        );

        background.add(
                card
        );

        return background;
    }

    // ============================================================
    // TEXT FIELD
    // ============================================================

    private JTextField createTextField() {

        JTextField field =
                new JTextField();

        field.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        field.setPreferredSize(
                new Dimension(
                        100,
                        42
                )
        );

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        field.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                BORDER,
                                1,
                                true
                        ),
                        BorderFactory.createEmptyBorder(
                                8,
                                12,
                                8,
                                12
                        )
                )
        );

        field.addFocusListener(
                new FocusAdapter() {

                    @Override
                    public void focusGained(
                            FocusEvent e
                    ) {

                        field.setBorder(
                                new CompoundBorder(
                                        new LineBorder(
                                                GREEN,
                                                2,
                                                true
                                        ),
                                        BorderFactory
                                                .createEmptyBorder(
                                                        7,
                                                        11,
                                                        7,
                                                        11
                                                )
                                )
                        );
                    }

                    @Override
                    public void focusLost(
                            FocusEvent e
                    ) {

                        field.setBorder(
                                new CompoundBorder(
                                        new LineBorder(
                                                BORDER,
                                                1,
                                                true
                                        ),
                                        BorderFactory
                                                .createEmptyBorder(
                                                        8,
                                                        12,
                                                        8,
                                                        12
                                                )
                                )
                        );
                    }
                }
        );

        return field;
    }

    // ============================================================
    // SHOW / HIDE PASSWORD
    // ============================================================

    private void togglePassword() {

        if (
                password.getEchoChar()
                        == (char) 0
        ) {

            password.setEchoChar('•');

            showPassword.setText(
                    "Show"
            );

        } else {

            password.setEchoChar(
                    (char) 0
            );

            showPassword.setText(
                    "Hide"
            );
        }
    }

    // ============================================================
    // LOGIN
    // ============================================================

    private void performLogin() {

        String u =
                username.getText().trim();

        String p =
                new String(
                        password.getPassword()
                );

        if (u.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your username.",
                    "Login",
                    JOptionPane.WARNING_MESSAGE
            );

            username.requestFocus();

            return;
        }

        if (p.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your password.",
                    "Login",
                    JOptionPane.WARNING_MESSAGE
            );

            password.requestFocus();

            return;
        }

        // Disable button while checking
        login.setEnabled(false);

        try {

            conn c =
                    new conn();

            if (c.c == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed.",
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE
                );

                login.setEnabled(true);

                return;
            }

            String sql =
                    "SELECT id " +
                    "FROM admin " +
                    "WHERE username=? " +
                    "AND password=?";

            PreparedStatement ps =
                    c.c.prepareStatement(
                            sql
                    );

            ps.setString(
                    1,
                    u
            );

            ps.setString(
                    2,
                    p
            );

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login successful!",
                        "Welcome",
                        JOptionPane.INFORMATION_MESSAGE
                );

                rs.close();

                ps.close();

                c.c.close();

                dispose();

                new AdminDashboard(u);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );

                password.setText("");

                password.requestFocus();
            }

            rs.close();

            ps.close();

            c.c.close();

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Database error:\n"
                            + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {

            login.setEnabled(true);
        }
    }

    // ============================================================
    // ACTION LISTENER
    // ============================================================

    @Override
    public void actionPerformed(
            ActionEvent e
    ) {

        if (
                e.getSource()
                        == clear
        ) {

            username.setText("");

            password.setText("");

            username.requestFocus();

        }

        else if (
                e.getSource()
                        == login
        ) {

            performLogin();
        }
    }

    // ============================================================
    // MAIN
    // ============================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> new AdminLogin()
        );
    }
}