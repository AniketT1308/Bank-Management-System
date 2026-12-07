
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class Transaction extends JFrame implements ActionListener {

    JButton deposit, Withdrawl, miniStatement, pinChange,
            fastCash, balanceEnquiry, exit;

    String pin;

    private final Color navy = new Color(12, 28, 55);
    private final Color blue = new Color(35, 105, 220);
    private final Color green = new Color(27, 145, 92);
    private final Color purple = new Color(112, 83, 210);
    private final Color orange = new Color(225, 133, 40);
    private final Color cyan = new Color(20, 145, 165);
    private final Color steelBlue = new Color(75, 100, 155);
    private final Color red = new Color(175, 48, 62);

    public Transaction(String pin) {
        this.pin = pin;
        initializeUI();
    }

    private void initializeUI() {

        setTitle("Secure Bank - ATM Transactions");
        setSize(900, 720);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= ROOT PANEL =================

        JPanel background = new JPanel(null);
        background.setBackground(navy);
        setContentPane(background);

        // Optional ATM background image
        URL imgURL = Transaction.class.getResource("/icon/atm.jpg");

        if (imgURL != null) {
            ImageIcon original = new ImageIcon(imgURL);
            Image scaled = original.getImage().getScaledInstance(
                    900, 720, Image.SCALE_SMOOTH);

            JLabel image = new JLabel(new ImageIcon(scaled));
            image.setBounds(0, 0, 900, 720);
            background.add(image);

            // Add the main panel on top of the background image.
            buildTransactionPanel(image);
        } else {
            System.out.println(
                    "ATM image not found. Using solid background.");
            buildTransactionPanel(background);
        }

        setVisible(true);
    }

    // ================= MAIN TRANSACTION PANEL =================

    private void buildTransactionPanel(JComponent parent) {

        JPanel mainPanel = new RoundedPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(95, 35, 710, 625);

        // Add panel first; then add all its child components.
        parent.add(mainPanel);

        // ================= HEADER =================

        JLabel logo = new JLabel("\u25C6");
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(new Color(104, 184, 255));
        logo.setBounds(40, 22, 40, 40);
        mainPanel.add(logo);

        JLabel bankName = new JLabel("SECURE BANK");
        bankName.setFont(new Font("Arial", Font.BOLD, 25));
        bankName.setForeground(Color.WHITE);
        bankName.setBounds(83, 22, 320, 35);
        mainPanel.add(bankName);

        JLabel bankSubtitle = new JLabel(
                "YOUR MONEY. YOUR SECURITY.");
        bankSubtitle.setFont(
                new Font("Arial", Font.PLAIN, 11));
        bankSubtitle.setForeground(
                new Color(188, 205, 230));
        bankSubtitle.setBounds(85, 55, 320, 22);
        mainPanel.add(bankSubtitle);

        JLabel secureLabel = new JLabel(
                "\u2713 SECURE SESSION");
        secureLabel.setFont(
                new Font("Arial", Font.BOLD, 11));
        secureLabel.setForeground(
                new Color(145, 238, 184));
        secureLabel.setHorizontalAlignment(
                SwingConstants.RIGHT);
        secureLabel.setBounds(460, 35, 205, 25);
        mainPanel.add(secureLabel);

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(91, 112, 143));
        separator.setBounds(35, 88, 640, 1);
        mainPanel.add(separator);

        // ================= TITLE =================

        JLabel heading = new JLabel("ATM TRANSACTIONS");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(
                SwingConstants.CENTER);
        heading.setBounds(55, 105, 600, 38);
        mainPanel.add(heading);

        JLabel subtitle = new JLabel(
                "Choose a service to continue");
        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(
                new Color(197, 210, 230));
        subtitle.setHorizontalAlignment(
                SwingConstants.CENTER);
        subtitle.setBounds(55, 143, 600, 25);
        mainPanel.add(subtitle);

        // ================= TRANSACTION BUTTONS =================

        deposit = createButton(
                "Deposit Money", 50, 190, blue);
        mainPanel.add(deposit);

        Withdrawl = createButton(
                "Withdraw Cash", 365, 190, green);
        mainPanel.add(Withdrawl);

        fastCash = createButton(
                "Fast Cash", 50, 275, orange);
        mainPanel.add(fastCash);

        miniStatement = createButton(
                "Mini Statement", 365, 275, purple);
        mainPanel.add(miniStatement);

        balanceEnquiry = createButton(
                "Balance Enquiry", 50, 360, cyan);
        mainPanel.add(balanceEnquiry);

        pinChange = createButton(
                "Change PIN", 365, 360, steelBlue);
        mainPanel.add(pinChange);

        // ================= EXIT BUTTON =================

        exit = createButton(
                "EXIT SESSION", 190, 455, red);

        exit.setBounds(190, 455, 330, 48);
        exit.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(exit);

        // ================= FOOTER =================

        JLabel footer = new JLabel(
                "SECURE BANKING  |  THANK YOU FOR BANKING WITH US");
        footer.setFont(
                new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(
                new Color(174, 195, 220));
        footer.setHorizontalAlignment(
                SwingConstants.CENTER);
        footer.setBounds(50, 555, 610, 25);
        mainPanel.add(footer);

        // Ensure every component is laid out and displayed.
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // ================= ROUNDED PANEL =================

    private class RoundedPanel extends JPanel {

        RoundedPanel() {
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
                    0, 0, new Color(9, 22, 43, 250),
                    getWidth(), getHeight(),
                    new Color(19, 42, 72, 250));

            g2.setPaint(gradient);

            g2.fillRoundRect(
                    0, 0,
                    getWidth() - 1,
                    getHeight() - 1,
                    30, 30);

            g2.setColor(new Color(120, 165, 220, 160));
            g2.setStroke(new BasicStroke(1.2f));

            g2.drawRoundRect(
                    0, 0,
                    getWidth() - 1,
                    getHeight() - 1,
                    30, 30);

            g2.dispose();
        }
    }

    // ================= BUTTON CREATION =================

    private JButton createButton(
            String text, int x, int y, Color color) {

        JButton button = new JButton(text);

        button.setBounds(x, y, 295, 62);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setVisible(true);
        button.setEnabled(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.setHorizontalAlignment(
                SwingConstants.LEFT);

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(255, 255, 255, 55), 1),
                new EmptyBorder(0, 22, 0, 10)));

        // Button hover effect
        button.addMouseListener(new MouseAdapter() {

            private final Color normalColor = color;
            private final Color hoverColor = color.brighter();

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(normalColor);
            }
        });

        button.addActionListener(this);

        return button;
    }

    // ================= BUTTON ACTIONS =================

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == exit) {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
            }

        } else if (ae.getSource() == deposit) {

            dispose();
            new Deposite6(pin);

        } else if (ae.getSource() == Withdrawl) {

            dispose();
            new Withdrawl(pin);

        } else if (ae.getSource() == fastCash) {

            dispose();
            new FastCash(pin);

        } else if (ae.getSource() == pinChange) {

            dispose();
            new PinChange(pin);

        } else if (ae.getSource() == miniStatement) {

        	 dispose();
             new miniStatement(pin);

        } else if (ae.getSource() == balanceEnquiry) {

            dispose();
            new balanceEnquiry(pin);
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new Transaction("1234"));
    }
}
