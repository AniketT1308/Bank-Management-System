
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Deposite6 extends JFrame implements ActionListener {

    JTextField amount;
    JButton deposit, back;
    String pin;

    private final Color darkBlue = new Color(12, 29, 58);
    private final Color blue = new Color(28, 110, 220);
    private final Color white = Color.WHITE;

    Deposite6(String pin) {
        this.pin = pin;

        setTitle("ATM - Cash Deposit");
        setLayout(null);
        setSize(900, 900);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Load ATM background image
        ImageIcon icon = null;
        java.net.URL imageURL =
                ClassLoader.getSystemResource("icon/atm.jpg");

        if (imageURL != null) {
            Image img = new ImageIcon(imageURL).getImage()
                    .getScaledInstance(900, 900, Image.SCALE_SMOOTH);
            icon = new ImageIcon(img);
        }

        JLabel background = new JLabel();
        background.setBounds(0, 0, 900, 900);
        background.setLayout(null);

        if (icon != null) {
            background.setIcon(icon);
        } else {
            background.setOpaque(true);
            background.setBackground(darkBlue);
            System.out.println("ATM background image not found!");
        }

        // Main heading
        JLabel heading = new JLabel("CASH DEPOSIT");
        heading.setBounds(170, 205, 400, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(white);
        background.add(heading);

        // Subtitle
        JLabel subtitle = new JLabel("Deposit money into your account");
        subtitle.setBounds(172, 250, 400, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(220, 230, 245));
        background.add(subtitle);

        // Amount label
        JLabel amountLabel = new JLabel("ENTER DEPOSIT AMOUNT");
        amountLabel.setBounds(172, 305, 350, 25);
        amountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        amountLabel.setForeground(white);
        background.add(amountLabel);

        // Currency symbol
        JLabel rupee = new JLabel("\u20B9");
        rupee.setBounds(180, 350, 35, 45);
        rupee.setFont(new Font("Arial", Font.BOLD, 27));
        rupee.setForeground(darkBlue);
        background.add(rupee);

        // Amount input
        amount = new JTextField();
        amount.setBounds(215, 350, 300, 45);
        amount.setFont(new Font("Arial", Font.BOLD, 22));
        amount.setForeground(darkBlue);
        amount.setBackground(white);
        amount.setCaretColor(blue);
        amount.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(190, 205, 225), 1),
                new EmptyBorder(5, 8, 5, 8)
        ));
        background.add(amount);

        // Deposit button
        deposit = new JButton("DEPOSIT MONEY");
        deposit.setBounds(180, 440, 335, 45);
        deposit.setFont(new Font("Arial", Font.BOLD, 15));
        deposit.setForeground(white);
        deposit.setBackground(blue);
        deposit.setFocusPainted(false);
        deposit.setBorderPainted(false);
        deposit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deposit.addActionListener(this);
        background.add(deposit);

        // Back button
        back = new JButton("BACK TO TRANSACTIONS");
        back.setBounds(180, 500, 335, 45);
        back.setFont(new Font("Arial", Font.BOLD, 14));
        back.setForeground(white);
        back.setBackground(new Color(65, 78, 100));
        back.setFocusPainted(false);
        back.setBorderPainted(false);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);
        background.add(back);

        // Footer
        JLabel footer = new JLabel(
                "SECURE BANKING  |  THANK YOU FOR BANKING WITH US");
        footer.setBounds(135, 690, 600, 25);
        footer.setFont(new Font("Arial", Font.BOLD, 11));
        footer.setForeground(white);
        background.add(footer);

        add(background);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == deposit) {

            String number = amount.getText().trim();

            // Empty field validation
            if (number.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter the deposit amount.",
                        "Amount Required",
                        JOptionPane.WARNING_MESSAGE
                );
                amount.requestFocus();
                return;
            }

            double depositAmount;

            // Numeric validation
            try {
                depositAmount = Double.parseDouble(number);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid numeric amount.",
                        "Invalid Amount",
                        JOptionPane.ERROR_MESSAGE
                );
                amount.requestFocus();
                return;
            }

            // Positive amount validation
            if (!Double.isFinite(depositAmount)
                    || depositAmount <= 0
                    || depositAmount > 99999999999999.99) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid positive amount.",
                        "Invalid Amount",
                        JOptionPane.WARNING_MESSAGE
                );
                amount.requestFocus();
                return;
            }

            // Store the deposit
            try {
                conn c = new conn();
                if (c.c == null) {
                    throw new SQLException("Database connection is unavailable.");
                }

                // Use parameters instead of concatenating user/account data into SQL.
                String query = "INSERT INTO bank (pin, date, type, amount) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = c.c.prepareStatement(query)) {
                    ps.setString(1, pin);
                    ps.setDate(2, new java.sql.Date(System.currentTimeMillis()));
                    ps.setString(3, "Deposit");
                    ps.setBigDecimal(4, java.math.BigDecimal.valueOf(depositAmount));
                    ps.executeUpdate();
                } finally {
                    try { c.c.close(); } catch (SQLException ignored) { }
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Rs. " + String.format(
                                java.util.Locale.US,
                                "%.2f", depositAmount)
                                + " deposited successfully!",
                        "Deposit Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();
                new Transaction(pin);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Unable to complete the deposit.\n"
                                + "Please check your database connection.",
                        "Transaction Error",
                        JOptionPane.ERROR_MESSAGE
                );
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {

            dispose();
            new Transaction(pin);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Deposite6(""));
    }
}
