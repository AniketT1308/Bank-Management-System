
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.DecimalFormat;

public class balanceEnquiry extends JFrame implements ActionListener {

    private String pin;

    private JButton back, refresh;
    private JLabel balanceLabel, statusLabel, lastUpdatedLabel;
    private JPanel balanceBox;

    // Premium banking color palette
    private final Color darkGreen = new Color(12, 39, 31);
    private final Color green = new Color(24, 135, 84);
    private final Color brightGreen = new Color(45, 190, 119);
    private final Color background = new Color(243, 247, 245);
    private final Color darkText = new Color(32, 48, 40);
    private final Color mutedText = new Color(116, 130, 121);
    private final Color borderColor = new Color(222, 232, 225);

    public balanceEnquiry(String pin) {
        this.pin = pin;

        initializeUI();
        loadBalance();
    }

    private void initializeUI() {

        setTitle("Bank Management System | Balance Enquiry");
        setSize(1000, 700);
        setMinimumSize(new Dimension(850, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(null);
        root.setBackground(background);
        setContentPane(root);

        // ================= HEADER =================

        JPanel header = new GradientPanel(
                darkGreen, new Color(24, 100, 66));
        header.setLayout(null);
        header.setBounds(0, 0, 1000, 125);
        root.add(header);

        JLabel logo = new JLabel("◆");
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(new Color(133, 238, 177));
        logo.setBounds(42, 24, 45, 40);
        header.add(logo);

        JLabel bankName = new JLabel("SECURE BANK");
        bankName.setFont(new Font("Arial", Font.BOLD, 23));
        bankName.setForeground(Color.WHITE);
        bankName.setBounds(88, 23, 300, 30);
        header.add(bankName);

        JLabel bankSubtitle = new JLabel(
                "SMART BANKING  •  YOUR MONEY, YOUR CONTROL");
        bankSubtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        bankSubtitle.setForeground(new Color(198, 225, 207));
        bankSubtitle.setBounds(90, 56, 420, 22);
        header.add(bankSubtitle);

        JLabel pageTitle = new JLabel("BALANCE ENQUIRY");
        pageTitle.setFont(new Font("Arial", Font.BOLD, 17));
        pageTitle.setForeground(Color.WHITE);
        pageTitle.setHorizontalAlignment(SwingConstants.RIGHT);
        pageTitle.setBounds(675, 37, 275, 30);
        header.add(pageTitle);

        // ================= WELCOME SECTION =================

        JLabel welcome = new JLabel("Your Account Overview");
        welcome.setFont(new Font("Arial", Font.BOLD, 27));
        welcome.setForeground(darkText);
        welcome.setBounds(55, 151, 600, 40);
        root.add(welcome);

        JLabel description = new JLabel(
                "View your current balance and account status.");
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(mutedText);
        description.setBounds(57, 190, 600, 25);
        root.add(description);

        // ================= BALANCE CARD =================

        balanceBox = new GradientPanel(
                new Color(17, 70, 49),
                new Color(27, 145, 86));
        balanceBox.setLayout(null);
        balanceBox.setBounds(55, 235, 875, 220);
        root.add(balanceBox);

        JLabel balanceHeading = new JLabel("TOTAL AVAILABLE BALANCE");
        balanceHeading.setFont(
                new Font("Arial", Font.BOLD, 13));
        balanceHeading.setForeground(
                new Color(208, 239, 219));
        balanceHeading.setBounds(35, 30, 350, 25);
        balanceBox.add(balanceHeading);

        JLabel currency = new JLabel("\u20B9");
        currency.setFont(new Font("Arial", Font.BOLD, 39));
        currency.setForeground(Color.WHITE);
        currency.setBounds(33, 69, 45, 60);
        balanceBox.add(currency);

        balanceLabel = new JLabel("0.00");
        balanceLabel.setFont(
                new Font("Arial", Font.BOLD, 43));
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setBounds(75, 70, 690, 60);
        balanceBox.add(balanceLabel);

        // Available status pill
        JPanel statusPill = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 7, 5));
        statusPill.setBackground(new Color(220, 255, 231));
        statusPill.setBounds(35, 151, 155, 32);

        JLabel statusDot = new JLabel("\u25CF");
        statusDot.setFont(new Font("Arial", Font.BOLD, 11));
        statusDot.setForeground(green);
        statusPill.add(statusDot);

        statusLabel = new JLabel("BALANCE LOADED");
        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 10));
        statusLabel.setForeground(darkGreen);
        statusPill.add(statusLabel);

        balanceBox.add(statusPill);

        JLabel secure = new JLabel("\u2713 Secure banking");
        secure.setFont(new Font("Arial", Font.PLAIN, 13));
        secure.setForeground(new Color(221, 246, 229));
        secure.setHorizontalAlignment(SwingConstants.RIGHT);
        secure.setBounds(665, 166, 175, 22);
        balanceBox.add(secure);

        // ================= ACCOUNT DETAILS CARD =================

        JPanel infoCard = new JPanel(null);
        infoCard.setBackground(Color.WHITE);
        infoCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                new EmptyBorder(10, 10, 10, 10)));
        infoCard.setBounds(55, 480, 875, 92);
        root.add(infoCard);

        JLabel infoTitle = new JLabel("ACCOUNT INFORMATION");
        infoTitle.setFont(new Font("Arial", Font.BOLD, 12));
        infoTitle.setForeground(mutedText);
        infoTitle.setBounds(22, 12, 250, 22);
        infoCard.add(infoTitle);

        JLabel accountValue = new JLabel(
                "Account PIN: " + maskPin(pin));
        accountValue.setFont(
                new Font("Arial", Font.BOLD, 15));
        accountValue.setForeground(darkText);
        accountValue.setBounds(22, 43, 300, 25);
        infoCard.add(accountValue);

        JLabel accountStatus = new JLabel(
                "\u2713  Account session active");
        accountStatus.setFont(
                new Font("Arial", Font.PLAIN, 13));
        accountStatus.setForeground(green);
        accountStatus.setBounds(550, 43, 280, 25);
        infoCard.add(accountStatus);

        // ================= LAST UPDATED =================

        lastUpdatedLabel = new JLabel("Last updated: Loading...");
        lastUpdatedLabel.setFont(
                new Font("Arial", Font.PLAIN, 11));
        lastUpdatedLabel.setForeground(mutedText);
        lastUpdatedLabel.setBounds(57, 585, 400, 22);
        root.add(lastUpdatedLabel);

        // ================= BUTTONS =================

        back = new JButton("\u2190  BACK TO MENU");
        back.setBounds(555, 615, 180, 40);
        styleButton(back, new Color(230, 238, 233),
                darkGreen);
        back.addActionListener(this);
        root.add(back);

        refresh = new JButton("\u21BB  REFRESH BALANCE");
        refresh.setBounds(745, 615, 185, 40);
        styleButton(refresh, green, Color.WHITE);
        refresh.addActionListener(this);
        root.add(refresh);

        setVisible(true);
    }

    // ================= GRADIENT PANEL =================

    private static class GradientPanel extends JPanel {

        private final Color startColor;
        private final Color endColor;

        GradientPanel(Color startColor, Color endColor) {
            this.startColor = startColor;
            this.endColor = endColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            GradientPaint gradient = new GradientPaint(
                    0, 0, startColor,
                    getWidth(), getHeight(), endColor);

            g2.setPaint(gradient);
            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 22, 22);

            g2.dispose();
        }
    }

    // ================= BUTTON STYLING =================

    private void styleButton(
            JButton button, Color bg, Color fg) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(fg);
        button.setBackground(bg);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(
                8, 12, 8, 12));
    }

    // ================= LOAD BALANCE =================

    private void loadBalance() {

        balanceLabel.setText("Loading...");
        statusLabel.setText("PLEASE WAIT");

        Connection connection = null;

        try {
            conn c = new conn();
            connection = c.c;

            String query =
                    "SELECT COALESCE(SUM(CASE " +
                    "WHEN LOWER(type) LIKE '%deposit%' " +
                    "THEN amount " +
                    "WHEN LOWER(type) LIKE '%withdraw%' " +
                    "THEN -amount " +
                    "ELSE 0 END), 0) AS balance " +
                    "FROM bank WHERE pin = ?";

            try (PreparedStatement ps =
                         connection.prepareStatement(query)) {

                ps.setString(1, pin);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        double balance = rs.getDouble("balance");

                        DecimalFormat format =
                                new DecimalFormat("#,##,##0.00");

                        balanceLabel.setText(format.format(balance));

                        if (balance > 0) {
                            statusLabel.setText("BALANCE AVAILABLE");
                        } else {
                            statusLabel.setText("ZERO BALANCE");
                        }

                        lastUpdatedLabel.setText(
                                "Last updated: " +
                                new java.text.SimpleDateFormat(
                                        "dd MMM yyyy, hh:mm a")
                                        .format(new java.util.Date()));
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            balanceLabel.setText("--");
            statusLabel.setText("LOAD FAILED");

            lastUpdatedLabel.setText(
                    "Unable to retrieve account balance.");

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load balance.\n" +
                    "Please check your database connection.",
                    "Balance Enquiry Error",
                    JOptionPane.ERROR_MESSAGE);

        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // ================= MASK PIN =================

    private String maskPin(String pin) {

        if (pin == null || pin.length() <= 2) {
            return "****";
        }

        return "*".repeat(pin.length() - 2)
                + pin.substring(pin.length() - 2);
    }

    // ================= BUTTON ACTIONS =================

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == back) {
            dispose();
            new Transaction(pin);

        } else if (ae.getSource() == refresh) {
            loadBalance();
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> new balanceEnquiry("1234"));
    }
}
