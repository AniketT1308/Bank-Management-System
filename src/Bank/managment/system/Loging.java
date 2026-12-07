package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.net.URL;

public class Loging extends JFrame implements ActionListener {

    private JButton login, clear, signup;
    private JTextField cardTextField;
    private JPasswordField pinTextField;

    private static final Color NAVY = new Color(18, 39, 68);
    private static final Color BLUE = new Color(31, 75, 121);
    private static final Color GOLD = new Color(226, 177, 75);
    private static final Color TEXT = new Color(35, 48, 65);
    private static final Color MUTED = new Color(112, 124, 139);

    public Loging() {
        setTitle("TRUST BANK | ATM Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 570);
        setLocationRelativeTo(null);
        setResizable(false);

        GradientPanel background = new GradientPanel();
        background.setLayout(null);
        setContentPane(background);

        // Left branding panel
        JLabel brandMark = new JLabel("◆");
        brandMark.setFont(new Font("SansSerif", Font.BOLD, 30));
        brandMark.setForeground(GOLD);
        brandMark.setBounds(55, 48, 45, 40);
        background.add(brandMark);

        JLabel bankName = new JLabel("TRUST BANK");
        bankName.setFont(new Font("SansSerif", Font.BOLD, 23));
        bankName.setForeground(Color.WHITE);
        bankName.setBounds(96, 49, 220, 38);
        background.add(bankName);

        JLabel welcome = new JLabel("Welcome back.");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 34));
        welcome.setForeground(Color.WHITE);
        welcome.setBounds(55, 160, 340, 48);
        background.add(welcome);

        JLabel subtitle = new JLabel("Secure access to your banking");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setForeground(new Color(220, 231, 244));
        subtitle.setBounds(57, 210, 330, 28);
        background.add(subtitle);

        // Optional logo image
        URL imgURL = Loging.class.getResource("/icon/logo.jpg");
        if (imgURL != null) {
            ImageIcon original = new ImageIcon(imgURL);
            Image scaled = original.getImage().getScaledInstance(112, 112, Image.SCALE_SMOOTH);
            JLabel logo = new JLabel(new ImageIcon(scaled));
            logo.setBounds(58, 300, 112, 112);
            background.add(logo);
        }

        JLabel securityNote = new JLabel("●  Your banking. Protected.");
        securityNote.setFont(new Font("SansSerif", Font.BOLD, 13));
        securityNote.setForeground(new Color(221, 232, 244));
        securityNote.setBounds(57, 465, 280, 25);
        background.add(securityNote);

        // Rounded white login card
        RoundedPanel card = new RoundedPanel(26, Color.WHITE);
        card.setLayout(null);
        card.setBounds(430, 42, 435, 465);
        background.add(card);

        JLabel formTitle = new JLabel("Sign in to your account");
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 25));
        formTitle.setForeground(TEXT);
        formTitle.setBounds(38, 34, 360, 36);
        card.add(formTitle);

        JLabel formSubtitle = new JLabel("Enter your card details to continue.");
        formSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formSubtitle.setForeground(MUTED);
        formSubtitle.setBounds(40, 72, 340, 24);
        card.add(formSubtitle);

        JLabel cardLabel = new JLabel("CARD NUMBER");
        cardLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        cardLabel.setForeground(TEXT);
        cardLabel.setBounds(40, 122, 300, 22);
        card.add(cardLabel);

        cardTextField = createInputField("Enter your card number");
        cardTextField.setBounds(40, 148, 355, 43);
        card.add(cardTextField);

        JLabel pinLabel = new JLabel("ATM PIN");
        pinLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        pinLabel.setForeground(TEXT);
        pinLabel.setBounds(40, 211, 300, 22);
        card.add(pinLabel);

        pinTextField = new JPasswordField();
        styleInput(pinTextField);
        pinTextField.setEchoChar('\u2022');
        pinTextField.setBounds(40, 237, 355, 43);
        card.add(pinTextField);

        login = createButton("SIGN IN", GOLD, NAVY);
        login.setBounds(40, 309, 355, 44);
        login.addActionListener(this);
        card.add(login);

        clear = createButton("CLEAR FIELDS", new Color(239, 243, 248), TEXT);
        clear.setBounds(40, 365, 170, 40);
        clear.addActionListener(this);
        card.add(clear);

        signup = createButton("OPEN AN ACCOUNT", new Color(239, 243, 248), TEXT);
        signup.setBounds(225, 365, 170, 40);
        signup.addActionListener(this);
        card.add(signup);

        JLabel footer = new JLabel("Please keep your PIN confidential.", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setForeground(MUTED);
        footer.setBounds(40, 420, 355, 20);
        card.add(footer);

        getRootPane().setDefaultButton(login);
        setVisible(true);
    }

    private JTextField createInputField(String placeholder) {
        JTextField field = new JTextField();
        styleInput(field);
        field.setToolTipText(placeholder);
        return field;
    }

    private void styleInput(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setForeground(TEXT);
        field.setBackground(new Color(250, 251, 253));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 225, 234), 1, true),
                new EmptyBorder(8, 12, 8, 12)));
    }

    private JButton createButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        button.setOpaque(true);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");
            cardTextField.requestFocusInWindow();
            return;
        }

        if (ae.getSource() == login) {
            String cardNo = cardTextField.getText().trim();
            String pin = new String(pinTextField.getPassword());

            if (cardNo.isEmpty() || pin.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter both your card number and PIN.",
                        "Missing Details", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                conn c = new conn();
                String query = "SELECT * FROM login WHERE cardnumber = ? AND pin = ?";

                try (PreparedStatement ps = c.c.prepareStatement(query)) {
                    ps.setString(1, cardNo);
                    ps.setString(2, pin);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(this, "Login successful.",
                                    "Welcome", JOptionPane.INFORMATION_MESSAGE);
                            setVisible(false);
                            new Transaction(pin);
                        } else {
                            JOptionPane.showMessageDialog(this,
                                    "Invalid card number or PIN. Please try again.",
                                    "Sign-in Failed", JOptionPane.ERROR_MESSAGE);
                            pinTextField.setText("");
                            pinTextField.requestFocusInWindow();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Unable to connect to the database. Please check your connection.",
                        "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == signup) {
            setVisible(false);
            new SignupOne();
        }
    }

    private static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setPaint(new GradientPaint(0, 0, NAVY, getWidth(), getHeight(), BLUE));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    private static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color fill;

        RoundedPanel(int radius, Color fill) {
            this.radius = radius;
            this.fill = fill;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Loging::new);
    }
}
