
package Bank.managment.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class miniStatement extends JFrame implements ActionListener {

    private final String pinnumber;

    private JTable transactionTable;
    private DefaultTableModel tableModel;
    private JLabel balanceLabel;
    private JLabel accountLabel;
    private JButton backButton;
    private JButton refreshButton;

    private final Color DARK_GREEN = new Color(18, 48, 42);
    private final Color GREEN = new Color(35, 122, 75);
    private final Color GOLD = new Color(212, 175, 55);
    private final Color LIGHT_BG = new Color(245, 247, 246);

    private final NumberFormat currencyFormat =
            NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    public miniStatement(String pinnumber) {
        this.pinnumber = pinnumber;

        setTitle("Bank Management System - Mini Statement");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(LIGHT_BG);
        setLayout(null);

        // Header
        JPanel header = new JPanel(null);
        header.setBounds(0, 0, 950, 105);
        header.setBackground(DARK_GREEN);
        add(header);

        JLabel title = new JLabel("MINI STATEMENT");
        title.setBounds(35, 22, 500, 38);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        header.add(title);

        JLabel subtitle = new JLabel("Your recent banking transactions");
        subtitle.setBounds(38, 62, 500, 22);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(220, 230, 225));
        header.add(subtitle);

        // Account information
        JPanel accountPanel = new JPanel(null);
        accountPanel.setBounds(30, 125, 890, 85);
        accountPanel.setBackground(Color.WHITE);
        accountPanel.setBorder(BorderFactory.createLineBorder(
                new Color(220, 226, 222)));
        add(accountPanel);

        JLabel accountTitle = new JLabel("ACCOUNT INFORMATION");
        accountTitle.setBounds(20, 12, 250, 22);
        accountTitle.setFont(new Font("Arial", Font.BOLD, 13));
        accountTitle.setForeground(GREEN);
        accountPanel.add(accountTitle);

        accountLabel = new JLabel("Account PIN: ****");
        accountLabel.setBounds(20, 42, 350, 25);
        accountLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        accountLabel.setForeground(DARK_GREEN);
        accountPanel.add(accountLabel);

        JLabel balanceTitle = new JLabel("AVAILABLE BALANCE");
        balanceTitle.setBounds(590, 12, 260, 22);
        balanceTitle.setFont(new Font("Arial", Font.BOLD, 12));
        balanceTitle.setForeground(Color.GRAY);
        accountPanel.add(balanceTitle);

        balanceLabel = new JLabel("₹ 0.00");
        balanceLabel.setBounds(590, 35, 270, 35);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 24));
        balanceLabel.setForeground(GREEN);
        accountPanel.add(balanceLabel);

        // Transaction heading
        JLabel transactionTitle = new JLabel("RECENT TRANSACTIONS");
        transactionTitle.setBounds(35, 225, 400, 30);
        transactionTitle.setFont(new Font("Arial", Font.BOLD, 18));
        transactionTitle.setForeground(DARK_GREEN);
        add(transactionTitle);

        // Table model
        String[] columns = {"Date", "Transaction Type", "Amount (₹)"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        transactionTable = new JTable(tableModel);
        transactionTable.setRowHeight(35);
        transactionTable.setFont(new Font("Arial", Font.PLAIN, 14));
        transactionTable.setBackground(Color.WHITE);
        transactionTable.setForeground(new Color(45, 55, 50));
        transactionTable.setSelectionBackground(new Color(220, 238, 226));
        transactionTable.setSelectionForeground(DARK_GREEN);
        transactionTable.setShowVerticalLines(false);
        transactionTable.setGridColor(new Color(235, 238, 236));
        transactionTable.setFillsViewportHeight(true);

        transactionTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));
        transactionTable.getTableHeader().setBackground(DARK_GREEN);
        transactionTable.getTableHeader().setForeground(Color.WHITE);
        transactionTable.getTableHeader().setPreferredSize(
                new Dimension(100, 40));

        // Align amount values to the right
        DefaultTableCellRenderer rightRenderer =
                new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        transactionTable.getColumnModel().getColumn(2)
                .setCellRenderer(rightRenderer);

        JScrollPane scrollPane = new JScrollPane(transactionTable);
        scrollPane.setBounds(30, 265, 890, 245);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(220, 226, 222)));
        add(scrollPane);

        // Buttons
        refreshButton = new JButton("REFRESH");
        refreshButton.setBounds(545, 535, 165, 42);
        styleButton(refreshButton, GREEN);
        refreshButton.addActionListener(this);
        add(refreshButton);

        backButton = new JButton("BACK");
        backButton.setBounds(730, 535, 165, 42);
        styleButton(backButton, GOLD);
        backButton.setForeground(Color.BLACK);
        backButton.addActionListener(this);
        add(backButton);

        JLabel footer = new JLabel(
                "BANK MANAGEMENT SYSTEM | Keep your banking information secure",
                SwingConstants.CENTER);
        footer.setBounds(0, 590, 950, 25);
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        add(footer);

        loadStatement();

        setVisible(true);
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void loadStatement() {

        tableModel.setRowCount(0);

        BigDecimal balance = BigDecimal.ZERO;

        /*
         * Your bank table columns:
         * pin, date, type, amount
         *
         * Amount is stored as VARCHAR, so CAST is used
         * to calculate the balance numerically.
         */
        String balanceQuery =
                "SELECT type, amount FROM bank WHERE pin = ?";

        String statementQuery =
                "SELECT date, type, amount FROM bank " +
                "WHERE pin = ? ORDER BY date DESC LIMIT 10";

        try {
            conn database = new conn();

            if (database.c == null || database.c.isClosed()) {
                throw new SQLException("Database connection is unavailable.");
            }

            try (PreparedStatement ps =
                         database.c.prepareStatement(balanceQuery)) {

                ps.setString(1, pinnumber);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String type = rs.getString("type");
                        String amountText = rs.getString("amount");

                        if (amountText == null || amountText.trim().isEmpty()) {
                            continue;
                        }

                        BigDecimal amount = new BigDecimal(amountText.trim());

                        if (type != null &&
                                type.equalsIgnoreCase("Deposit")) {
                            balance = balance.add(amount);
                        } else if (type != null &&
                                type.equalsIgnoreCase("Withdraw")) {
                            balance = balance.subtract(amount);
                        }
                    }
                }
            }

            try (PreparedStatement ps =
                         database.c.prepareStatement(statementQuery)) {

                ps.setString(1, pinnumber);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String date = rs.getString("date");
                        String type = rs.getString("type");
                        String amountText = rs.getString("amount");

                        BigDecimal amount = new BigDecimal(
                                amountText == null ||
                                amountText.trim().isEmpty()
                                        ? "0"
                                        : amountText.trim());

                        tableModel.addRow(new Object[]{
                                date == null ? "" : date,
                                type == null ? "" : type,
                                currencyFormat.format(amount)
                        });
                    }
                }
            }

            accountLabel.setText("Account PIN: ****");
            balanceLabel.setText(currencyFormat.format(balance));

            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "No transactions found for this account.",
                        "Mini Statement",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (SQLException | NumberFormatException ex) {
            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load mini statement.\n" + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == refreshButton) {
            loadStatement();
        }

        if (ae.getSource() == backButton) {
            dispose();
            new Transaction(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new miniStatement(""));
    }
}
