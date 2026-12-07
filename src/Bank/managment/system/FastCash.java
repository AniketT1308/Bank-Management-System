
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.sql.*;
import java.math.BigDecimal;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    private JButton amount100, amount500, amount1000, amount2000,
            amount5000, amount10000, back;

    private final String pin;

    private static final Color NAVY = new Color(14, 34, 62);
    private static final Color BLUE = new Color(26, 67, 111);
    private static final Color GOLD = new Color(232, 181, 75);
    private static final Color WHITE = Color.WHITE;

    public FastCash(String pin) {
        this.pin = pin;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("TRUST BANK | Fast Cash");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 900);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setLayout(null);

        URL imgURL = FastCash.class.getResource("/icon/atm.jpg");
        JLabel background;

        if (imgURL != null) {
            ImageIcon original = new ImageIcon(imgURL);
            Image scaled = original.getImage().getScaledInstance(
                    900, 900, Image.SCALE_SMOOTH);
            background = new JLabel(new ImageIcon(scaled));
        } else {
            background = new JLabel();
            background.setOpaque(true);
            background.setBackground(NAVY);
        }

        background.setBounds(0, 0, 900, 900);
        background.setLayout(null);
        setContentPane(background);

        // Main ATM panel
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(8, 24, 45, 225));
        panel.setBounds(115, 205, 670, 475);
        panel.setBorder(BorderFactory.createLineBorder(
                new Color(232, 181, 75, 190), 2));
        background.add(panel);

        JLabel brand = new JLabel("◆  TRUST BANK");
        brand.setForeground(WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 20));
        brand.setBounds(32, 22, 280, 30);
        panel.add(brand);

        JLabel badge = new JLabel("FAST CASH");
        badge.setForeground(GOLD);
        badge.setFont(new Font("SansSerif", Font.BOLD, 13));
        badge.setHorizontalAlignment(SwingConstants.RIGHT);
        badge.setBounds(430, 24, 200, 25);
        panel.add(badge);

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(255, 255, 255, 100));
        separator.setBounds(32, 65, 606, 2);
        panel.add(separator);

        JLabel heading = new JLabel("SELECT WITHDRAWAL AMOUNT");
        heading.setForeground(WHITE);
        heading.setFont(new Font("SansSerif", Font.BOLD, 23));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBounds(30, 88, 610, 36);
        panel.add(heading);

        JLabel subheading = new JLabel(
                "Choose a preset amount below");
        subheading.setForeground(new Color(211, 222, 235));
        subheading.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subheading.setHorizontalAlignment(SwingConstants.CENTER);
        subheading.setBounds(30, 125, 610, 24);
        panel.add(subheading);

        amount100 = createAmountButton(
                "₹ 100", "100", 70, 175, panel);
        amount500 = createAmountButton(
                "₹ 500", "500", 350, 175, panel);
        amount1000 = createAmountButton(
                "₹ 1,000", "1000", 70, 245, panel);
        amount2000 = createAmountButton(
                "₹ 2,000", "2000", 350, 245, panel);
        amount5000 = createAmountButton(
                "₹ 5,000", "5000", 70, 315, panel);
        amount10000 = createAmountButton(
                "₹ 10,000", "10000", 350, 315, panel);

        back = new JButton("←  BACK TO TRANSACTIONS");
        back.setBounds(170, 395, 330, 42);
        back.setFont(new Font("SansSerif", Font.BOLD, 13));
        back.setForeground(WHITE);
        back.setBackground(new Color(65, 79, 96));
        back.setFocusPainted(false);
        back.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 195, 210), 1),
                new EmptyBorder(8, 14, 8, 14)));
        back.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR));
        back.addActionListener(this);
        panel.add(back);

        JLabel footer = new JLabel(
                "SECURE BANKING  •  PLEASE TAKE YOUR CASH");
        footer.setForeground(new Color(220, 228, 237));
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBounds(115, 700, 670, 25);
        background.add(footer);

        JButton close = new JButton("×");
        close.setBounds(850, 12, 36, 34);
        close.setFont(new Font("SansSerif", Font.BOLD, 23));
        close.setForeground(WHITE);
        close.setBackground(new Color(150, 42, 42));
        close.setBorderPainted(false);
        close.setFocusPainted(false);
        close.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR));
        close.addActionListener(e -> dispose());
        background.add(close);

        setVisible(true);
    }

    private JButton createAmountButton(
            String label, String amount, int x, int y,
            JPanel parent) {

        JButton button = new JButton(label);
        button.setActionCommand(amount);
        button.setBounds(x, y, 250, 52);
        button.setFont(new Font("SansSerif", Font.BOLD, 18));
        button.setForeground(WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GOLD, 1),
                new EmptyBorder(8, 12, 8, 12)));

        button.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(39, 91, 145));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(BLUE);
            }
        });

        button.addActionListener(this);
        parent.add(button);

        return button;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == back) {
            dispose();
            new Transaction(pin).setVisible(true);
            return;
        }

        String amountText = ae.getActionCommand();
        BigDecimal withdrawalAmount;

        try {
            withdrawalAmount = new BigDecimal(amountText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a valid withdrawal amount.",
                    "Invalid Amount",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Withdraw ₹" + String.format("%,.2f",
                        withdrawalAmount) + " from your account?",
                "Confirm Withdrawal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Connection connection = null;
        boolean originalAutoCommit = true;

        try {
            conn databaseConnection = new conn();
            connection = databaseConnection.c;

            if (connection == null || connection.isClosed()) {
                throw new SQLException(
                        "Database connection is not available.");
            }

            originalAutoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);

            BigDecimal balance = BigDecimal.ZERO;

            /*
             * Calculate the balance from the transaction history.
             * Lock matching rows while the transaction is running.
             */
            String balanceQuery =
                    "SELECT type, amount FROM bank " +
                    "WHERE pin = ? FOR UPDATE";

            try (PreparedStatement ps =
                         connection.prepareStatement(balanceQuery)) {

                ps.setString(1, pin);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        String type = rs.getString("type");
                        String amountValue = rs.getString("amount");

                        if (amountValue == null
                                || amountValue.trim().isEmpty()) {
                            continue;
                        }

                        BigDecimal transactionAmount;

                        try {
                            transactionAmount = new BigDecimal(
                                    amountValue.trim());
                        } catch (NumberFormatException ex) {
                            throw new SQLException(
                                    "Invalid amount stored in bank table: "
                                            + amountValue, ex);
                        }

                        if (type == null) {
                            continue;
                        }

                        if ("Deposit".equalsIgnoreCase(type)) {
                            balance = balance.add(transactionAmount);

                        } else if ("Withdraw".equalsIgnoreCase(type)
                                || "Withdrawal".equalsIgnoreCase(type)) {

                            balance = balance.subtract(
                                    transactionAmount);
                        }
                    }
                }
            }

            if (balance.compareTo(withdrawalAmount) < 0) {
                connection.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "Insufficient balance.\n\n"
                                + "Available balance: ₹"
                                + String.format("%,.2f", balance)
                                + "\nRequested amount: ₹"
                                + String.format("%,.2f",
                                        withdrawalAmount),
                        "Withdrawal Failed",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String insertQuery =
                    "INSERT INTO bank (pin, date, type, amount) " +
                    "VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps =
                         connection.prepareStatement(insertQuery)) {

                ps.setString(1, pin);

                // Your bank.date column is VARCHAR(50).
                ps.setString(2, new Date().toString());

                ps.setString(3, "Withdraw");
                ps.setString(4, withdrawalAmount.toPlainString());

                int rowsInserted = ps.executeUpdate();

                if (rowsInserted != 1) {
                    throw new SQLException(
                            "Withdrawal transaction was not inserted.");
                }
            }

            connection.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "Withdrawal successful!\n\n"
                            + "Amount debited: ₹"
                            + String.format("%,.2f",
                                    withdrawalAmount)
                            + "\nRemaining balance: ₹"
                            + String.format("%,.2f",
                                    balance.subtract(withdrawalAmount)),
                    "Transaction Complete",
                    JOptionPane.INFORMATION_MESSAGE);

            dispose();
            new Transaction(pin).setVisible(true);

        } catch (Exception e) {

            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
            }

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to complete withdrawal.\n\n"
                            + "Error: " + e.getMessage()
                            + "\n\nCheck the Eclipse Console for details.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);

        } finally {

            if (connection != null) {
                try {
                    connection.setAutoCommit(originalAutoCommit);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> new FastCash("1234"));
    }
}
