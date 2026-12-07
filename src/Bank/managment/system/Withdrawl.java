
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.*;
import java.text.DecimalFormat;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {

    JTextField amount;
    JButton withdraw, back;
    String pin;

    private JLabel statusLabel;

    private final Color navy = new Color(12, 29, 55);
    private final Color darkGreen = new Color(15, 65, 46);
    private final Color green = new Color(25, 135, 84);
    private final Color lightGreen = new Color(224, 247, 233);
    private final Color darkText = new Color(32, 48, 40);
    private final Color mutedText = new Color(110, 125, 116);
    private final Color red = new Color(190, 55, 65);

    public Withdrawl(String pin) {
        this.pin = pin;
        initializeUI();
    }

    // ================= INITIALIZE UI =================

    private void initializeUI() {

        setTitle("Secure Bank | Cash Withdrawal");
        setSize(900, 720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Background panel
        BackgroundPanel background = new BackgroundPanel();
        background.setLayout(null);
        background.setBackground(navy);
        setContentPane(background);

        // ================= HEADER =================

        JPanel header = new JPanel(null);
        header.setOpaque(false);
        header.setBounds(0, 0, 900, 105);
        background.add(header);

        JLabel logo = new JLabel("\u25C6");
        logo.setFont(new Font("Arial", Font.BOLD, 31));
        logo.setForeground(new Color(130, 230, 170));
        logo.setBounds(45, 24, 40, 40);
        header.add(logo);

        JLabel bankName = new JLabel("SECURE BANK");
        bankName.setFont(new Font("Arial", Font.BOLD, 25));
        bankName.setForeground(Color.WHITE);
        bankName.setBounds(88, 22, 320, 35);
        header.add(bankName);

        JLabel bankSubtitle = new JLabel(
                "YOUR MONEY. YOUR SECURITY.");
        bankSubtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        bankSubtitle.setForeground(new Color(200, 220, 210));
        bankSubtitle.setBounds(90, 57, 350, 20);
        header.add(bankSubtitle);

        JLabel pageName = new JLabel("CASH WITHDRAWAL");
        pageName.setFont(new Font("Arial", Font.BOLD, 16));
        pageName.setForeground(Color.WHITE);
        pageName.setHorizontalAlignment(SwingConstants.RIGHT);
        pageName.setBounds(580, 35, 270, 25);
        header.add(pageName);

        // ================= MAIN CARD =================

        JPanel card = new RoundedPanel(
                Color.WHITE, new Color(225, 235, 228));
        card.setLayout(null);
        card.setBounds(115, 130, 670, 475);
        background.add(card);

        // Card heading
        JLabel heading = new JLabel("Withdraw Cash");
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(darkText);
        heading.setBounds(40, 28, 400, 40);
        card.add(heading);

        JLabel description = new JLabel(
                "Enter the amount you want to withdraw from your account.");
        description.setFont(new Font("Arial", Font.PLAIN, 13));
        description.setForeground(mutedText);
        description.setBounds(42, 70, 590, 25);
        card.add(description);

        // Decorative divider
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(225, 232, 227));
        separator.setBounds(40, 108, 590, 1);
        card.add(separator);

        // Amount label
        JLabel amountLabel = new JLabel("WITHDRAWAL AMOUNT");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 13));
        amountLabel.setForeground(darkText);
        amountLabel.setBounds(42, 132, 300, 25);
        card.add(amountLabel);

        // Amount input box
        JPanel amountBox = new JPanel(null);
        amountBox.setBackground(new Color(244, 249, 245));
        amountBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(198, 218, 203), 1),
                new EmptyBorder(5, 10, 5, 10)));
        amountBox.setBounds(40, 165, 590, 68);
        card.add(amountBox);

        JLabel rupee = new JLabel("\u20B9");
        rupee.setFont(new Font("Arial", Font.BOLD, 29));
        rupee.setForeground(green);
        rupee.setBounds(18, 12, 40, 42);
        amountBox.add(rupee);

        amount = new JTextField();
        amount.setFont(new Font("Arial", Font.BOLD, 25));
        amount.setForeground(darkText);
        amount.setCaretColor(green);
        amount.setBorder(null);
        amount.setOpaque(false);
        amount.setBounds(58, 12, 500, 42);
        amount.addActionListener(this);
        amountBox.add(amount);

        // Helper text
        JLabel helper = new JLabel(
                "Enter a positive amount with up to 2 decimal places.");
        helper.setFont(new Font("Arial", Font.PLAIN, 12));
        helper.setForeground(mutedText);
        helper.setBounds(42, 240, 570, 22);
        card.add(helper);

        // Security information
        JPanel securityBox = new JPanel(null);
        securityBox.setBackground(lightGreen);
        securityBox.setBounds(40, 280, 590, 55);
        card.add(securityBox);

        JLabel securityIcon = new JLabel("\u2713");
        securityIcon.setFont(new Font("Arial", Font.BOLD, 22));
        securityIcon.setForeground(green);
        securityIcon.setBounds(16, 12, 30, 30);
        securityBox.add(securityIcon);

        JLabel securityText = new JLabel(
                "Your transaction will be checked before processing.");
        securityText.setFont(new Font("Arial", Font.PLAIN, 13));
        securityText.setForeground(darkGreen);
        securityText.setBounds(48, 14, 525, 25);
        securityBox.add(securityText);

        // Status
        statusLabel = new JLabel("Ready to withdraw");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(mutedText);
        statusLabel.setBounds(42, 346, 570, 22);
        card.add(statusLabel);

        // Withdraw button
        withdraw = new JButton("WITHDRAW CASH");
        withdraw.setBounds(40, 385, 285, 48);
        styleButton(withdraw, green, Color.WHITE);
        withdraw.addActionListener(this);
        card.add(withdraw);

        // Back button
        back = new JButton("\u2190  BACK TO MENU");
        back.setBounds(345, 385, 285, 48);
        styleButton(back, new Color(232, 239, 234), darkGreen);
        back.addActionListener(this);
        card.add(back);

        // Footer
        JLabel footer = new JLabel(
                "\uD83D\uDD12  SECURE BANKING  |  PROTECT YOUR PIN");
        footer.setFont(new Font("Arial", Font.BOLD, 11));
        footer.setForeground(new Color(205, 222, 213));
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBounds(150, 630, 600, 25);
        background.add(footer);

        setVisible(true);
        amount.requestFocusInWindow();
    }

    // ================= BACKGROUND PANEL =================

    private class BackgroundPanel extends JPanel {

        private Image backgroundImage;

        BackgroundPanel() {
            URL url = Withdrawl.class.getResource("/icon/atm.jpg");

            if (url == null) {
                url = Withdrawl.class.getClassLoader()
                        .getResource("icon/atm.jpg");
            }

            if (url != null) {
                backgroundImage = new ImageIcon(url).getImage();
            } else {
                System.out.println(
                        "ATM image not found. Using solid background.");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (backgroundImage != null) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BILINEAR);

                g2.drawImage(
                        backgroundImage,
                        0, 0, getWidth(), getHeight(), this);

                // Dark overlay for better contrast
                g2.setColor(new Color(8, 25, 43, 175));
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.dispose();
            }
        }
    }

    // ================= ROUNDED CARD =================

    private class RoundedPanel extends JPanel {

        private final Color fill;
        private final Color border;

        RoundedPanel(Color fill, Color border) {
            this.fill = fill;
            this.border = border;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(fill);
            g2.fillRoundRect(
                    0, 0, getWidth() - 1, getHeight() - 1,
                    24, 24);

            g2.setColor(border);
            g2.drawRoundRect(
                    0, 0, getWidth() - 1, getHeight() - 1,
                    24, 24);

            g2.dispose();
        }
    }

    // ================= BUTTON STYLE =================

    private void styleButton(
            JButton button, Color bg, Color fg) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(fg);
        button.setBackground(bg);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        Color hover = bg.brighter();

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bg);
            }
        });
    }

    // ================= DATABASE BALANCE =================

    private BigDecimal getBalance(Connection connection)
            throws SQLException {

        String query =
                "SELECT COALESCE(SUM(CASE " +
                "WHEN LOWER(type) LIKE '%deposit%' THEN amount " +
                "WHEN LOWER(type) LIKE '%withdraw%' THEN -amount " +
                "ELSE 0 END), 0) AS balance " +
                "FROM bank WHERE pin = ?";

        try (PreparedStatement ps =
                     connection.prepareStatement(query)) {

            ps.setString(1, pin);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BigDecimal balance = rs.getBigDecimal("balance");

                    return balance == null
                            ? BigDecimal.ZERO : balance;
                }
            }
        }

        return BigDecimal.ZERO;
    }

    // ================= PROCESS WITHDRAWAL =================

    private void processWithdrawal() {

        String input = amount.getText().trim();

        if (input.isEmpty()) {
            showValidationError("Please enter the withdrawal amount.");
            return;
        }

        // Accept digits and an optional decimal point.
        if (!input.matches("\\d+(\\.\\d{1,2})?")) {
            showValidationError(
                    "Enter a valid amount, for example 500 or 500.50.");
            return;
        }

        BigDecimal withdrawalAmount;

        try {
            withdrawalAmount = new BigDecimal(input);
        } catch (NumberFormatException e) {
            showValidationError("Please enter a valid amount.");
            return;
        }

        if (withdrawalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            showValidationError("Amount must be greater than zero.");
            return;
        }

        Connection connection = null;
        boolean previousAutoCommit = true;

        try {
            conn db = new conn();
            connection = db.c;

            if (connection == null || connection.isClosed()) {
                throw new SQLException("Database connection unavailable.");
            }

            previousAutoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);

            // Lock this account's transaction rows while checking balance.
            String lockQuery =
                    "SELECT amount FROM bank WHERE pin = ? FOR UPDATE";

            try (PreparedStatement lock =
                         connection.prepareStatement(lockQuery)) {
                lock.setString(1, pin);

                try (ResultSet rs = lock.executeQuery()) {
                    while (rs.next()) {
                        // Read rows to acquire available row locks.
                    }
                }
            }

            BigDecimal currentBalance = getBalance(connection);

            if (withdrawalAmount.compareTo(currentBalance) > 0) {
                connection.rollback();

                statusLabel.setText("Insufficient balance");
                statusLabel.setForeground(red);

                JOptionPane.showMessageDialog(
                        this,
                        "Insufficient balance!\nAvailable balance: Rs. "
                                + currentBalance.toPlainString(),
                        "Withdrawal Failed",
                        JOptionPane.WARNING_MESSAGE);

                return;
            }

            String query =
                    "INSERT INTO bank (pin, date, type, amount) " +
                    "VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps =
                         connection.prepareStatement(query)) {

                ps.setString(1, pin);
                ps.setTimestamp(2, new Timestamp(new Date().getTime()));
                ps.setString(3, "Withdraw");
                ps.setBigDecimal(4, withdrawalAmount);

                ps.executeUpdate();
            }

            connection.commit();

            statusLabel.setText("Withdrawal completed successfully");
            statusLabel.setForeground(green);

            JOptionPane.showMessageDialog(
                    this,
                    "Rs. " + withdrawalAmount.toPlainString()
                            + " withdrawn successfully!",
                    "Withdrawal Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            dispose();
            new Transaction(pin);

        } catch (Exception e) {

            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            e.printStackTrace();

            statusLabel.setText("Transaction failed");
            statusLabel.setForeground(red);

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to complete withdrawal.\n" +
                    "Please check the database connection and table structure.\n\n" +
                    e.getMessage(),
                    "Transaction Error",
                    JOptionPane.ERROR_MESSAGE);

        } finally {

            if (connection != null) {
                try {
                    connection.setAutoCommit(previousAutoCommit);
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void showValidationError(String message) {

        statusLabel.setText("Please check the amount entered");
        statusLabel.setForeground(red);

        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid Withdrawal Amount",
                JOptionPane.WARNING_MESSAGE);

        amount.requestFocusInWindow();
    }

    // ================= BUTTON ACTIONS =================

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == withdraw || ae.getSource() == amount) {
            processWithdrawal();

        } else if (ae.getSource() == back) {
            dispose();
            new Transaction(pin);
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> new Withdrawl("1234"));
    }
}
