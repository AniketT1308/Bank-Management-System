
package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Signupthree extends JFrame implements ActionListener {

    private static final Color NAVY = new Color(19, 35, 58);
    private static final Color NAVY_LIGHT = new Color(30, 51, 77);
    private static final Color GOLD = new Color(207, 164, 75);
    private static final Color BACKGROUND = new Color(246, 248, 251);
    private static final Color TEXT = new Color(38, 52, 72);
    private static final Color MUTED = new Color(112, 126, 145);
    private static final Color BORDER = new Color(225, 231, 239);

    private final String formno;
    private final SecureRandom random = new SecureRandom();

    private JRadioButton r1, r2, r3, r4;
    private JCheckBox c1, c2, c3, c4, c5, c6, c7;
    private JButton submit, cancel;

    public Signupthree(String formno) {
        this.formno = formno;

        setTitle("Bank Management System | Account Details");
        setSize(1050, 780);
        setMinimumSize(new Dimension(900, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BACKGROUND);

        root.add(createSidebar(), BorderLayout.WEST);
        root.add(createMainContent(), BorderLayout.CENTER);

        setContentPane(root);
        setVisible(true);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(NAVY);
        sidebar.setBorder(new EmptyBorder(32, 23, 28, 23));

        JLabel brandIcon = new JLabel("\u25C8");
        brandIcon.setFont(new Font("SansSerif", Font.BOLD, 38));
        brandIcon.setForeground(GOLD);
        brandIcon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel brand = new JLabel("TRUST BANK");
        brand.setFont(new Font("SansSerif", Font.BOLD, 21));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("Banking made simple");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tagline.setForeground(new Color(185, 199, 216));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(brandIcon);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(tagline);
        sidebar.add(Box.createVerticalStrut(48));

        JLabel progressTitle = new JLabel("ACCOUNT OPENING");
        progressTitle.setFont(new Font("SansSerif", Font.BOLD, 11));
        progressTitle.setForeground(GOLD);
        sidebar.add(progressTitle);
        sidebar.add(Box.createVerticalStrut(22));

        addStep(sidebar, "01", "Personal Details", false);
        addStep(sidebar, "02", "Additional Details", false);
        addStep(sidebar, "03", "Account Details", true);

        sidebar.add(Box.createVerticalGlue());

        JPanel note = new JPanel();
        note.setLayout(new BoxLayout(note, BoxLayout.Y_AXIS));
        note.setBackground(NAVY_LIGHT);
        note.setBorder(new EmptyBorder(15, 13, 15, 13));
        note.setAlignmentX(Component.LEFT_ALIGNMENT);
        note.setMaximumSize(new Dimension(210, 100));

        JLabel secure = new JLabel("\u2713  Secure Registration");
        secure.setFont(new Font("SansSerif", Font.BOLD, 12));
        secure.setForeground(Color.WHITE);

        JLabel secureText = new JLabel(
                "<html><body style='width:155px'>Your account details are processed through the bank database.</body></html>");
        secureText.setFont(new Font("SansSerif", Font.PLAIN, 11));
        secureText.setForeground(new Color(195, 207, 222));

        note.add(secure);
        note.add(Box.createVerticalStrut(8));
        note.add(secureText);

        sidebar.add(note);
        sidebar.add(Box.createVerticalStrut(12));

        JLabel footer = new JLabel("BANK MANAGEMENT SYSTEM");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 9));
        footer.setForeground(new Color(145, 162, 184));
        sidebar.add(footer);

        return sidebar;
    }

    private void addStep(JPanel sidebar, String number,
                         String text, boolean active) {

        JPanel step = new JPanel(new FlowLayout(FlowLayout.LEFT, 11, 7));
        step.setOpaque(false);
        step.setAlignmentX(Component.LEFT_ALIGNMENT);
        step.setMaximumSize(new Dimension(210, 48));

        JLabel numberLabel = new JLabel(number, SwingConstants.CENTER);
        numberLabel.setPreferredSize(new Dimension(32, 32));
        numberLabel.setOpaque(true);
        numberLabel.setBackground(active ? GOLD : NAVY_LIGHT);
        numberLabel.setForeground(active ? NAVY : new Color(190, 202, 219));
        numberLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        JLabel textLabel = new JLabel(text);
        textLabel.setFont(new Font(
                "SansSerif", active ? Font.BOLD : Font.PLAIN, 12));
        textLabel.setForeground(active ? Color.WHITE :
                new Color(170, 187, 207));

        step.add(numberLabel);
        step.add(textLabel);
        sidebar.add(step);
        sidebar.add(Box.createVerticalStrut(8));
    }

    private JPanel createMainContent() {
        JPanel main = new JPanel(new BorderLayout(0, 0));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(27, 30, 22, 30));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 18, 0));

        JLabel page = new JLabel("STEP 3 OF 3  |  FINAL STEP");
        page.setFont(new Font("SansSerif", Font.BOLD, 11));
        page.setForeground(GOLD);
        page.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Complete Your Account");
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Choose your account type and the services you need.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(page);
        header.add(Box.createVerticalStrut(8));
        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(BACKGROUND);

        form.add(createAccountSection());
        form.add(Box.createVerticalStrut(15));
        form.add(createCardPreview());
        form.add(Box.createVerticalStrut(15));
        form.add(createServicesSection());
        form.add(Box.createVerticalStrut(12));

        JPanel declaration = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 0, 5));
        declaration.setOpaque(false);
        declaration.setAlignmentX(Component.LEFT_ALIGNMENT);

        c7 = new JCheckBox(
                "I confirm that the information provided is correct.");
        c7.setFont(new Font("SansSerif", Font.PLAIN, 12));
        c7.setForeground(TEXT);
        c7.setOpaque(false);
        c7.setFocusPainted(false);
        declaration.add(c7);

        form.add(declaration);

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        main.add(scroll, BorderLayout.CENTER);
        main.add(createButtonPanel(), BorderLayout.SOUTH);

        return main;
    }

    private JPanel createAccountSection() {
        JPanel section = createSection("01", "Choose Account Type",
                "Select the account that best suits your needs.");

        JPanel choices = new JPanel(new GridLayout(2, 2, 12, 10));
        choices.setOpaque(false);
        choices.setBorder(new EmptyBorder(12, 0, 2, 0));

        r1 = createRadio("Saving Account", "For everyday banking");
        r2 = createRadio("Fixed Deposit Account", "For fixed-term savings");
        r3 = createRadio("Current Account", "For business transactions");
        r4 = createRadio("Recurring Deposit Account",
                "For regular monthly savings");

        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2);
        group.add(r3);
        group.add(r4);

        choices.add(createChoiceCard(r1, "01"));
        choices.add(createChoiceCard(r2, "02"));
        choices.add(createChoiceCard(r3, "03"));
        choices.add(createChoiceCard(r4, "04"));

        section.add(choices);
        return section;
    }

    private JRadioButton createRadio(String title, String description) {
        JRadioButton radio = new JRadioButton(
                "<html><b>" + title + "</b><br><span style='font-size:10px'>"
                        + description + "</span></html>");

        radio.setFont(new Font("SansSerif", Font.PLAIN, 12));
        radio.setForeground(TEXT);
        radio.setOpaque(false);
        radio.setFocusPainted(false);
        radio.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        radio.setIconTextGap(9);
        return radio;
    }

    private JPanel createChoiceCard(JRadioButton radio, String number) {
        JPanel card = new JPanel(new BorderLayout(8, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(10, 10, 10, 8)));

        JLabel numberLabel = new JLabel(number);
        numberLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        numberLabel.setForeground(GOLD);

        JPanel left = new JPanel(new BorderLayout());
        left.setOpaque(false);
        left.add(numberLabel, BorderLayout.NORTH);

        card.add(left, BorderLayout.WEST);
        card.add(radio, BorderLayout.CENTER);

        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                radio.setSelected(true);
            }
        });

        return card;
    }

    private JPanel createCardPreview() {
        JPanel section = createSection("02", "Your Banking Credentials",
                "A card number and PIN will be generated when you submit.");

        JPanel preview = new JPanel(new GridLayout(1, 2, 15, 0));
        preview.setOpaque(false);
        preview.setBorder(new EmptyBorder(12, 0, 2, 0));

        JPanel cardNumberPanel = new JPanel();
        cardNumberPanel.setLayout(new BoxLayout(
                cardNumberPanel, BoxLayout.Y_AXIS));
        cardNumberPanel.setBackground(new Color(239, 244, 250));
        cardNumberPanel.setBorder(new EmptyBorder(13, 15, 13, 15));

        JLabel cardLabel = new JLabel("DEBIT CARD NUMBER");
        cardLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        cardLabel.setForeground(MUTED);

        JLabel cardValue = new JLabel("Generated after submission");
        cardValue.setFont(new Font("Monospaced", Font.BOLD, 13));
        cardValue.setForeground(NAVY);

        cardNumberPanel.add(cardLabel);
        cardNumberPanel.add(Box.createVerticalStrut(8));
        cardNumberPanel.add(cardValue);

        JPanel pinPanel = new JPanel();
        pinPanel.setLayout(new BoxLayout(pinPanel, BoxLayout.Y_AXIS));
        pinPanel.setBackground(new Color(239, 244, 250));
        pinPanel.setBorder(new EmptyBorder(13, 15, 13, 15));

        JLabel pinLabel = new JLabel("SECURITY PIN");
        pinLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        pinLabel.setForeground(MUTED);

        JLabel pinValue = new JLabel("4-digit PIN");
        pinValue.setFont(new Font("Monospaced", Font.BOLD, 13));
        pinValue.setForeground(NAVY);

        pinPanel.add(pinLabel);
        pinPanel.add(Box.createVerticalStrut(8));
        pinPanel.add(pinValue);

        preview.add(cardNumberPanel);
        preview.add(pinPanel);
        section.add(preview);

        return section;
    }

    private JPanel createServicesSection() {
        JPanel section = createSection("03", "Banking Services",
                "Select the services you would like to request.");

        JPanel services = new JPanel(new GridLayout(2, 3, 8, 7));
        services.setOpaque(false);
        services.setBorder(new EmptyBorder(12, 0, 2, 0));

        c1 = createCheckBox("ATM Card");
        c2 = createCheckBox("Internet Banking");
        c3 = createCheckBox("Mobile Banking");
        c4 = createCheckBox("Email & SMS Alerts");
        c5 = createCheckBox("Cheque Book");
        c6 = createCheckBox("E-Statement");

        services.add(c1);
        services.add(c2);
        services.add(c3);
        services.add(c4);
        services.add(c5);
        services.add(c6);

        section.add(services);
        return section;
    }

    private JCheckBox createCheckBox(String text) {
        JCheckBox box = new JCheckBox(text);
        box.setFont(new Font("SansSerif", Font.PLAIN, 12));
        box.setForeground(TEXT);
        box.setOpaque(false);
        box.setFocusPainted(false);
        return box;
    }

    private JPanel createSection(String number, String title,
                                 String subtitle) {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setBackground(Color.WHITE);
        section.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(15, 17, 15, 17)));
        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel heading = new JPanel(new BorderLayout(10, 0));
        heading.setOpaque(false);

        JLabel numberLabel = new JLabel(number, SwingConstants.CENTER);
        numberLabel.setPreferredSize(new Dimension(31, 31));
        numberLabel.setOpaque(true);
        numberLabel.setBackground(new Color(250, 244, 231));
        numberLabel.setForeground(new Color(155, 112, 35));
        numberLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        titleLabel.setForeground(NAVY);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subtitleLabel.setForeground(MUTED);

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(4));
        textPanel.add(subtitleLabel);

        heading.add(numberLabel, BorderLayout.WEST);
        heading.add(textPanel, BorderLayout.CENTER);

        section.add(heading);
        return section;
    }

    private JPanel createButtonPanel() {
        JPanel buttons = new JPanel(new FlowLayout(
                FlowLayout.RIGHT, 12, 12));
        buttons.setBackground(BACKGROUND);
        buttons.setBorder(new EmptyBorder(5, 0, 0, 0));

        cancel = new JButton("Cancel");
        styleButton(cancel, false);
        cancel.addActionListener(this);

        submit = new JButton("Create Account  \u2192");
        styleButton(submit, true);
        submit.addActionListener(this);

        buttons.add(cancel);
        buttons.add(submit);
        return buttons;
    }

    private void styleButton(JButton button, boolean primary) {
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(primary ? 175 : 105, 42));
        button.setBackground(primary ? NAVY : Color.WHITE);
        button.setForeground(primary ? Color.WHITE : NAVY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        primary ? NAVY : BORDER),
                new EmptyBorder(8, 12, 8, 12)));
        button.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancel) {
            dispose();
            new Loging().setVisible(true);
            return;
        }

        if (e.getSource() != submit) {
            return;
        }

        String accountType;

        if (r1.isSelected()) {
            accountType = "Saving";
        } else if (r2.isSelected()) {
            accountType = "Fixed Deposit";
        } else if (r3.isSelected()) {
            accountType = "Current";
        } else if (r4.isSelected()) {
            accountType = "Recurring";
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an account type.",
                    "Account Type Required",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!c7.isSelected()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please confirm the declaration before continuing.",
                    "Confirmation Required",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String cardnumber = "504093"
                + String.format("%010d",
                        random.nextInt(1_000_000_000));

        String pinnumber = String.format("%04d",
                random.nextInt(10000));

        List<String> selectedServices = new ArrayList<>();

        if (c1.isSelected()) selectedServices.add("ATM Card");
        if (c2.isSelected()) selectedServices.add("Internet Banking");
        if (c3.isSelected()) selectedServices.add("Mobile Banking");
        if (c4.isSelected()) selectedServices.add("Email Alerts");
        if (c5.isSelected()) selectedServices.add("Cheque Book");
        if (c6.isSelected()) selectedServices.add("E-Statement");

        String facilities = String.join(", ", selectedServices);

        Connection connection = null;
        boolean previousAutoCommit = true;

        submit.setEnabled(false);

        try {
            conn database = new conn();
            connection = database.c;

            if (connection == null || connection.isClosed()) {
                throw new SQLException(
                        "Database connection failed. Please check MySQL.");
            }

            previousAutoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);

            // Use the exact column name: facilities (plural).
            String signupQuery =
                    "INSERT INTO signupthree "
                    + "(formno, accountType, cardnumber, pinnumber, facilities) "
                    + "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps = connection.prepareStatement(
                    signupQuery)) {

                ps.setString(1, formno);
                ps.setString(2, accountType);
                ps.setString(3, cardnumber);
                ps.setString(4, pinnumber);
                ps.setString(5, facilities);

                ps.executeUpdate();
            }

            // The login table you showed has these three columns.
            // Do not insert a status value unless that column exists.
            String loginQuery =
                    "INSERT INTO login (formno, cardnumber, pin) "
                    + "VALUES (?, ?, ?)";

            try (PreparedStatement ps = connection.prepareStatement(
                    loginQuery)) {

                ps.setString(1, formno);
                ps.setString(2, cardnumber);
                ps.setString(3, pinnumber);

                ps.executeUpdate();
            }

            connection.commit();

            JOptionPane.showMessageDialog(
            	    this,
            	    "ACCOUNT CREATED SUCCESSFULLY!\n\n"
            	        + "Account Type: " + accountType + "\n"
            	        + "Card Number: " + cardnumber + "\n"
            	        + "PIN: " + pinnumber + "\n\n"
            	        + "Please keep your card number and PIN secure.",
            	    "Welcome to Trust Bank",
            	    JOptionPane.INFORMATION_MESSAGE);

            dispose();
            new Loging().setVisible(true);

        } catch (Exception ex) {
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    ex.addSuppressed(rollbackError);
                }
            }

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to create your account.\n\n"
                    + "Reason: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);

        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(previousAutoCommit);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            if (submit.isDisplayable()) {
                submit.setEnabled(true);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Signupthree("1234"));
    }
}
