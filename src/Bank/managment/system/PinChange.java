
package Bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PinChange extends JFrame implements ActionListener {

    private JPasswordField pin;
    private JPasswordField repin;

    private JButton changeButton;
    private JButton backButton;

    private final String pinnumber;

    private final Color DARK_GREEN = new Color(18, 48, 42);
    private final Color GOLD = new Color(212, 175, 55);
    private final Color LIGHT_BG = new Color(245, 247, 246);
    private final Color TEXT_COLOR = new Color(35, 45, 42);

    public PinChange(String pinnumber) {
        this.pinnumber = pinnumber;

        setTitle("ATM - Change PIN");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        getContentPane().setBackground(LIGHT_BG);
        setLayout(null);

        // Header
        JPanel header = new JPanel(null);
        header.setBackground(DARK_GREEN);
        header.setBounds(0, 0, 900, 100);
        add(header);

        JLabel title = new JLabel("CHANGE ATM PIN");
        title.setBounds(40, 25, 500, 40);
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(Color.WHITE);
        header.add(title);

        JLabel subtitle = new JLabel("Secure your account with a new PIN");
        subtitle.setBounds(42, 62, 500, 22);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(220, 230, 225));
        header.add(subtitle);

        // Card panel
        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setBounds(150, 145, 600, 350);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 227)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        add(card);

        JLabel icon = new JLabel("\uD83D\uDD10", SwingConstants.CENTER);
        icon.setBounds(250, 15, 100, 55);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 38));
        card.add(icon);

        JLabel heading = new JLabel("Update Your PIN", SwingConstants.CENTER);
        heading.setBounds(80, 70, 440, 30);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(DARK_GREEN);
        card.add(heading);

        JLabel label1 = new JLabel("Enter New 4-Digit PIN");
        label1.setBounds(65, 120, 220, 25);
        label1.setFont(new Font("Arial", Font.BOLD, 14));
        label1.setForeground(TEXT_COLOR);
        card.add(label1);

        pin = new JPasswordField();
        pin.setBounds(300, 118, 230, 35);
        pin.setFont(new Font("Arial", Font.PLAIN, 18));
        pin.setHorizontalAlignment(JTextField.CENTER);
        pin.setEchoChar('\u2022');
        pin.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 215, 210)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        card.add(pin);

        JLabel label2 = new JLabel("Confirm New PIN");
        label2.setBounds(65, 175, 220, 25);
        label2.setFont(new Font("Arial", Font.BOLD, 14));
        label2.setForeground(TEXT_COLOR);
        card.add(label2);

        repin = new JPasswordField();
        repin.setBounds(300, 173, 230, 35);
        repin.setFont(new Font("Arial", Font.PLAIN, 18));
        repin.setHorizontalAlignment(JTextField.CENTER);
        repin.setEchoChar('\u2022');
        repin.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 215, 210)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        card.add(repin);

        JLabel note = new JLabel("Your PIN must contain exactly 4 digits.");
        note.setBounds(65, 218, 465, 22);
        note.setFont(new Font("Arial", Font.ITALIC, 12));
        note.setForeground(Color.GRAY);
        card.add(note);

        changeButton = new JButton("CHANGE PIN");
        changeButton.setBounds(65, 260, 220, 42);
        changeButton.setFont(new Font("Arial", Font.BOLD, 14));
        changeButton.setBackground(DARK_GREEN);
        changeButton.setForeground(Color.WHITE);
        changeButton.setFocusPainted(false);
        changeButton.setBorderPainted(false);
        changeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        changeButton.addActionListener(this);
        card.add(changeButton);

        backButton = new JButton("BACK");
        backButton.setBounds(305, 260, 225, 42);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(GOLD);
        backButton.setForeground(Color.BLACK);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(this);
        card.add(backButton);

        // Footer
        JLabel footer = new JLabel(
                "BANK MANAGEMENT SYSTEM  |  Keep your PIN confidential",
                SwingConstants.CENTER
        );
        footer.setBounds(0, 530, 900, 25);
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(new Color(100, 110, 105));
        add(footer);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == backButton) {
            dispose();
            new Transaction(pinnumber).setVisible(true);
            return;
        }

        if (ae.getSource() == changeButton) {

            String newPin = new String(pin.getPassword()).trim();
            String confirmPin = new String(repin.getPassword()).trim();

            // Validate PIN
            if (!newPin.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid 4-digit numeric PIN.",
                        "Invalid PIN",
                        JOptionPane.WARNING_MESSAGE
                );
                pin.requestFocus();
                return;
            }

            if (newPin.equals(pinnumber)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Your new PIN must be different from your current PIN.",
                        "Invalid PIN",
                        JOptionPane.WARNING_MESSAGE
                );
                pin.requestFocus();
                return;
            }

            if (!newPin.equals(confirmPin)) {
                JOptionPane.showMessageDialog(
                        this,
                        "The new PIN and confirmation PIN do not match.",
                        "PIN Mismatch",
                        JOptionPane.WARNING_MESSAGE
                );
                repin.setText("");
                repin.requestFocus();
                return;
            }

            changeButton.setEnabled(false);

            changePinInDatabase(newPin);
        }
    }

    private void changePinInDatabase(String newPin) {

        Connection connection = null;

        try {
            conn database = new conn();
            connection = database.c;

            if (connection == null || connection.isClosed()) {
                throw new SQLException("Database connection is unavailable.");
            }

            connection.setAutoCommit(false);

            try {
                // 1. Update transaction history
                try (PreparedStatement ps = connection.prepareStatement(
                        "UPDATE bank SET pin = ? WHERE pin = ?")) {

                    ps.setString(1, newPin);
                    ps.setString(2, pinnumber);
                    ps.executeUpdate();
                }

                // 2. Update login table
                try (PreparedStatement ps = connection.prepareStatement(
                        "UPDATE login SET pin = ? WHERE pin = ?")) {

                    ps.setString(1, newPin);
                    ps.setString(2, pinnumber);

                    int updated = ps.executeUpdate();

                    if (updated == 0) {
                        throw new SQLException(
                                "Current PIN was not found in the login table."
                        );
                    }
                }

                // 3. Update signupthree table
                try (PreparedStatement ps = connection.prepareStatement(
                        "UPDATE signupthree SET pinnumber = ? WHERE pinnumber = ?")) {

                    ps.setString(1, newPin);
                    ps.setString(2, pinnumber);
                    ps.executeUpdate();
                }

                connection.commit();

                JOptionPane.showMessageDialog(
                        this,
                        "Your ATM PIN has been changed successfully!",
                        "PIN Changed",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();
                new Transaction(newPin).setVisible(true);

            } catch (SQLException ex) {

                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    ex.addSuppressed(rollbackError);
                }

                throw ex;
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to change your PIN.\n\n" + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            changeButton.setEnabled(true);

        } finally {

            if (connection != null) {
                try {
                    if (!connection.isClosed()) {
                        connection.setAutoCommit(true);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PinChange(""));
    }
}
