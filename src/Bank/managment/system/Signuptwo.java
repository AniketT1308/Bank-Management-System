package Bank.managment.system;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.regex.Pattern;

public class Signuptwo extends JFrame implements ActionListener {

    private static final Color NAVY = new Color(17, 34, 57);
    private static final Color NAVY_LIGHT = new Color(29, 52, 79);
    private static final Color GOLD = new Color(207, 164, 75);
    private static final Color BACKGROUND = new Color(244, 247, 251);
    private static final Color INK = new Color(39, 52, 72);
    private static final Color MUTED = new Color(112, 126, 145);
    private static final Color LINE = new Color(225, 231, 239);
    private static final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 12);

    private JTextField pan, aadhar;
    private JButton next, back;
    private JRadioButton Syes, Sno, eyes, eno;
    private JComboBox<String> relligion, category, occupation, education, income;
    private String formno;

    public Signuptwo(String formno) {
        this.formno = formno;

        setTitle("Trust Bank | Additional Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1080, 800);
        setMinimumSize(new Dimension(920, 720));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BACKGROUND);
        root.add(createSidebar(), BorderLayout.WEST);
        root.add(createMainPanel(), BorderLayout.CENTER);
        setContentPane(root);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(NAVY);
        sidebar.setBorder(new EmptyBorder(30, 23, 25, 23));

        JLabel emblem = new JLabel("\u25C8");
        emblem.setFont(new Font("SansSerif", Font.BOLD, 39));
        emblem.setForeground(GOLD);
        emblem.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel brand = new JLabel("TRUST BANK");
        brand.setFont(new Font("SansSerif", Font.BOLD, 22));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("Banking made simple");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tagline.setForeground(new Color(184, 198, 216));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(emblem);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(tagline);
        sidebar.add(Box.createVerticalStrut(48));

        JLabel progress = new JLabel("ACCOUNT OPENING");
        progress.setFont(new Font("SansSerif", Font.BOLD, 11));
        progress.setForeground(GOLD);
        sidebar.add(progress);
        sidebar.add(Box.createVerticalStrut(20));

        addStep(sidebar, "01", "Personal Details", false);
        addStep(sidebar, "02", "Additional Details", true);
        addStep(sidebar, "03", "Account Details", false);

        sidebar.add(Box.createVerticalGlue());

        RoundedPanel note = new RoundedPanel(17, NAVY_LIGHT);
        note.setLayout(new BoxLayout(note, BoxLayout.Y_AXIS));
        note.setBorder(new EmptyBorder(15, 13, 15, 13));
        note.setAlignmentX(Component.LEFT_ALIGNMENT);
        note.setMaximumSize(new Dimension(215, 115));

        JLabel noteTitle = new JLabel("\u2713  Your information");
        noteTitle.setFont(LABEL_FONT);
        noteTitle.setForeground(Color.WHITE);
        JLabel noteText = new JLabel(
                "<html><body style='width:155px'>Please enter accurate details so your account application can be processed.</body></html>");
        noteText.setFont(new Font("SansSerif", Font.PLAIN, 11));
        noteText.setForeground(new Color(194, 207, 222));

        note.add(noteTitle);
        note.add(Box.createVerticalStrut(8));
        note.add(noteText);
        sidebar.add(note);
        sidebar.add(Box.createVerticalStrut(14));

        JLabel footer = new JLabel("BANK MANAGEMENT SYSTEM");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 9));
        footer.setForeground(new Color(144, 161, 182));
        sidebar.add(footer);

        return sidebar;
    }

    private void addStep(JPanel sidebar, String number, String name, boolean active) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 11, 7));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(215, 48));

        JLabel badge = new JLabel(number, SwingConstants.CENTER);
        badge.setPreferredSize(new Dimension(33, 33));
        badge.setOpaque(true);
        badge.setBackground(active ? GOLD : NAVY_LIGHT);
        badge.setForeground(active ? NAVY : new Color(193, 204, 220));
        badge.setFont(new Font("SansSerif", Font.BOLD, 12));

        JLabel label = new JLabel(name);
        label.setFont(new Font("SansSerif", active ? Font.BOLD : Font.PLAIN, 12));
        label.setForeground(active ? Color.WHITE : new Color(171, 187, 207));

        row.add(badge);
        row.add(label);
        sidebar.add(row);
        sidebar.add(Box.createVerticalStrut(7));
    }

    private JPanel createMainPanel() {
        JPanel main = new JPanel(new BorderLayout(0, 15));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(27, 28, 20, 28));

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel step = new JLabel("STEP 2 OF 3  \u2022  ADDITIONAL INFORMATION");
        step.setFont(new Font("SansSerif", Font.BOLD, 11));
        step.setForeground(new Color(157, 114, 39));

        JLabel title = new JLabel("Tell us a little more");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel("Complete your profile to continue your account application.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        header.add(step);
        header.add(Box.createVerticalStrut(7));
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);
        main.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(new EmptyBorder(2, 0, 8, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 7, 7, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;

        RoundedPanel personal = createSection("01", "Personal & financial details",
                "Select the options that describe you.");
        JPanel detailsGrid = new JPanel(new GridLayout(3, 2, 16, 13));
        detailsGrid.setOpaque(false);
        detailsGrid.setBorder(new EmptyBorder(17, 2, 2, 2));

        relligion = createCombo(new String[]{
                "Select religion", "Hindu", "Muslim", "Buddhist", "Sikh", "Christian", "Other"});
        category = createCombo(new String[]{
                "Select category", "General", "OBC", "SC", "ST", "Other"});
        income = createCombo(new String[]{
                "Select income range", "Not disclosed", "Below 1,50,000",
                "Below 2,50,000", "Below 5,00,000", "Up to 10,00,000"});
        education = createCombo(new String[]{
                "Select education", "Non-Graduate", "Graduate",
                "Post-Graduate", "Doctorate", "Other"});
        occupation = createCombo(new String[]{
                "Select occupation", "Salaried", "Self-employed",
                "Business", "Student", "Retired", "Other"});

        detailsGrid.add(fieldPanel("Religion", relligion));
        detailsGrid.add(fieldPanel("Category", category));
        detailsGrid.add(fieldPanel("Annual Income", income));
        detailsGrid.add(fieldPanel("Education", education));
        detailsGrid.add(fieldPanel("Occupation", occupation));
        detailsGrid.add(fieldPanel("Application Number", createReadOnlyField(
                formno == null || formno.trim().isEmpty() ? "Will be assigned by the application" : formno)));

        personal.add(detailsGrid);
        gbc.gridwidth = 2;
        form.add(personal, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        RoundedPanel identity = createSection("02", "Identity verification",
                "Enter your identification details.");
        JPanel idGrid = new JPanel(new GridLayout(1, 2, 16, 0));
        idGrid.setOpaque(false);
        idGrid.setBorder(new EmptyBorder(17, 2, 2, 2));

        pan = new JTextField();
        styleTextField(pan);
        pan.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a)
                    throws javax.swing.text.BadLocationException {
                if (str == null) return;
                str = str.toUpperCase().replaceAll("[^A-Z0-9]", "");
                String current = getText(0, getLength());
                int max = 10 - current.length();
                if (max <= 0) return;
                if (str.length() > max) str = str.substring(0, max);
                super.insertString(offs, str, a);
            }
        });

        aadhar = new JTextField();
        styleTextField(aadhar);
        aadhar.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a)
                    throws javax.swing.text.BadLocationException {
                if (str == null) return;
                str = str.replaceAll("\\D", "");
                String current = getText(0, getLength());
                int max = 12 - current.length();
                if (max <= 0) return;
                if (str.length() > max) str = str.substring(0, max);
                super.insertString(offs, str, a);
            }
        });

        idGrid.add(fieldPanel("PAN Number", pan));
        idGrid.add(fieldPanel("Aadhaar Number", aadhar));
        identity.add(idGrid);

        gbc.gridy++;
        form.add(identity, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1;
        RoundedPanel flags = createSection("03", "Account profile",
                "Select both options below.");
        JPanel flagGrid = new JPanel(new GridLayout(2, 1, 0, 12));
        flagGrid.setOpaque(false);
        flagGrid.setBorder(new EmptyBorder(17, 2, 2, 2));

        Syes = new JRadioButton("Yes, I am a senior citizen");
        Sno = new JRadioButton("No, I am not a senior citizen");
        eyes = new JRadioButton("Yes, I have an existing account");
        eno = new JRadioButton("No, this is my first account");

        styleRadio(Syes); styleRadio(Sno); styleRadio(eyes); styleRadio(eno);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(Syes);
        seniorGroup.add(Sno);
        ButtonGroup existingGroup = new ButtonGroup();
        existingGroup.add(eyes);
        existingGroup.add(eno);

        JPanel seniorPanel = new JPanel();
        seniorPanel.setOpaque(false);
        seniorPanel.setLayout(new BoxLayout(seniorPanel, BoxLayout.Y_AXIS));
        JLabel seniorTitle = smallHeading("Senior citizen");
        seniorPanel.add(seniorTitle);
        JPanel seniorOptions = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 5));
        seniorOptions.setOpaque(false);
        seniorOptions.add(Syes);
        seniorOptions.add(Sno);
        seniorPanel.add(seniorOptions);

        JPanel existingPanel = new JPanel();
        existingPanel.setOpaque(false);
        existingPanel.setLayout(new BoxLayout(existingPanel, BoxLayout.Y_AXIS));
        JLabel existingTitle = smallHeading("Existing bank account");
        existingPanel.add(existingTitle);
        JPanel existingOptions = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 5));
        existingOptions.setOpaque(false);
        existingOptions.add(eyes);
        existingOptions.add(eno);
        existingPanel.add(existingOptions);

        flagGrid.add(seniorPanel);
        flagGrid.add(existingPanel);
        flags.add(flagGrid);
        form.add(flags, gbc);

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        main.add(scroll, BorderLayout.CENTER);
        main.add(createButtonPanel(), BorderLayout.SOUTH);
        return main;
    }

    private JComboBox<String> createCombo(String[] values) {
        JComboBox<String> combo = new JComboBox<>(values);
        combo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        combo.setForeground(INK);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(200, 38));
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                new EmptyBorder(3, 7, 3, 7)));
        return combo;
    }

    private JPanel fieldPanel(String label, JComponent field) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel title = smallHeading(label);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 39));
        field.setPreferredSize(new Dimension(250, 39));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createVerticalStrut(7));
        panel.add(field);
        return panel;
    }

    private JTextField createReadOnlyField(String value) {
        JTextField field = new JTextField(value);
        styleTextField(field);
        field.setEditable(false);
        field.setBackground(new Color(244, 247, 250));
        field.setForeground(MUTED);
        return field;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 12));
        field.setForeground(INK);
        field.setBackground(Color.WHITE);
        field.setCaretColor(NAVY);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                new EmptyBorder(9, 10, 9, 10)));
    }

    private void styleRadio(JRadioButton radio) {
        radio.setFont(new Font("SansSerif", Font.PLAIN, 11));
        radio.setForeground(INK);
        radio.setOpaque(false);
        radio.setFocusPainted(false);
        radio.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private JLabel smallHeading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(INK);
        return label;
    }

    private RoundedPanel createSection(String number, String title, String subtitle) {
        RoundedPanel panel = new RoundedPanel(16, Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(15, 16, 16, 16));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel heading = new JPanel(new BorderLayout(10, 0));
        heading.setOpaque(false);
        JLabel badge = new JLabel(number, SwingConstants.CENTER);
        badge.setPreferredSize(new Dimension(33, 33));
        badge.setOpaque(true);
        badge.setBackground(new Color(255, 248, 232));
        badge.setForeground(new Color(151, 108, 32));
        badge.setFont(new Font("SansSerif", Font.BOLD, 11));

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        titleLabel.setForeground(NAVY);
        JLabel subLabel = new JLabel(subtitle);
        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subLabel.setForeground(MUTED);
        titles.add(titleLabel);
        titles.add(Box.createVerticalStrut(4));
        titles.add(subLabel);

        heading.add(badge, BorderLayout.WEST);
        heading.add(titles, BorderLayout.CENTER);
        panel.add(heading);
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        panel.setBackground(BACKGROUND);

        back = new JButton("Back");
        next = new JButton("Continue  \u2192");
        styleButton(back, false);
        styleButton(next, true);
        back.addActionListener(this);
        next.addActionListener(this);

        panel.add(back);
        panel.add(next);
        return panel;
    }

    private void styleButton(JButton button, boolean primary) {
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(primary ? 155 : 100, 42));
        button.setBackground(primary ? NAVY : Color.WHITE);
        button.setForeground(primary ? Color.WHITE : NAVY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(primary ? NAVY : LINE),
                new EmptyBorder(8, 12, 8, 12)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	if (e.getSource() == back) {
    	    dispose();
    	    new SignupOne();
    	    return;
    	}
        if (e.getSource() != next) return;

        String sReligion = (String) relligion.getSelectedItem();
        String sCategory = (String) category.getSelectedItem();
        String sIncome = (String) income.getSelectedItem();
        String sEducation = (String) education.getSelectedItem();
        String sOccupation = (String) occupation.getSelectedItem();

        if (relligion.getSelectedIndex() == 0 ||
            category.getSelectedIndex() == 0 ||
            income.getSelectedIndex() == 0 ||
            education.getSelectedIndex() == 0 ||
            occupation.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select an option for every dropdown.",
                    "Incomplete Details", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sPan = pan.getText().trim().toUpperCase();
        String sAadhar = aadhar.getText().trim();

        if (!Pattern.matches("[A-Z]{5}[0-9]{4}[A-Z]", sPan)) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid PAN format (example: ABCDE1234F).",
                    "Invalid PAN", JOptionPane.WARNING_MESSAGE);
            pan.requestFocusInWindow();
            return;
        }

        if (!Pattern.matches("[0-9]{12}", sAadhar)) {
            JOptionPane.showMessageDialog(this,
                    "Aadhaar number must contain exactly 12 digits.",
                    "Invalid Aadhaar", JOptionPane.WARNING_MESSAGE);
            aadhar.requestFocusInWindow();
            return;
        }

        if ((!Syes.isSelected() && !Sno.isSelected()) ||
            (!eyes.isSelected() && !eno.isSelected())) {
            JOptionPane.showMessageDialog(this,
                    "Please answer both account profile questions.",
                    "Incomplete Profile", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sSenior = Syes.isSelected() ? "Yes" : "No";
        String sExisting = eyes.isSelected() ? "Yes" : "No";

        next.setEnabled(false);
        try {
            conn c = new conn();
            if (c.c == null || c.c.isClosed()) {
                throw new SQLException("Database connection is unavailable.");
            }

            String query = "INSERT INTO signuptwo "
                    + "(formno, relligion, category, income, education, occupation, "
                    + "pan, aadhar, seniorcitizen, exisitingaccount) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement ps = c.c.prepareStatement(query)) {
                ps.setString(1, formno);
                ps.setString(2, sReligion);
                ps.setString(3, sCategory);
                ps.setString(4, sIncome);
                ps.setString(5, sEducation);
                ps.setString(6, sOccupation);
                ps.setString(7, sPan);
                ps.setString(8, sAadhar);
                ps.setString(9, sSenior);
                ps.setString(10, sExisting);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this,
                    "Additional details saved successfully.",
                    "Saved", JOptionPane.INFORMATION_MESSAGE);

            dispose();
            new Signupthree(formno);

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Could not save additional details.\n\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            next.setEnabled(true);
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
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
            super.paintComponent(graphics);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Signuptwo("1234"));
    }
}
