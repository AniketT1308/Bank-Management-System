package Bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
import java.sql.*;

public class SignupOne extends JFrame implements ActionListener {

    long random;

    JTextField nameTextField, fnameTextField, emailTextField,
            anameTextField, pnameTextField, cnameTextField, snameTextField;

    JButton next;

    JRadioButton male, female, other, married, unmarried;

    JDateChooser dateChooser;

    private final Color navy = new Color(18, 38, 68);
    private final Color blue = new Color(31, 78, 121);
    private final Color gold = new Color(222, 174, 73);
    private final Color pageBg = new Color(241, 245, 250);
    private final Color textColor = new Color(40, 52, 68);

    SignupOne() {
        try {
            random = generateUniqueFormNumber();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to generate application number:\n" + e.getMessage(),
                    "Application Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        setTitle("Bank Management System | Personal Details");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 900);
        setMinimumSize(new Dimension(900, 800));
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(pageBg);

        // Gradient header
        GradientPanel header = new GradientPanel(navy, blue);
        header.setLayout(null);
        header.setBounds(0, 0, 960, 175);
        add(header);

        JLabel brand = new JLabel("◆  TRUST BANK");
        brand.setFont(new Font("SansSerif", Font.BOLD, 17));
        brand.setForeground(new Color(255, 255, 255));
        brand.setBounds(42, 22, 260, 28);
        header.add(brand);

        JLabel heading = new JLabel("Open Your Account");
        heading.setFont(new Font("SansSerif", Font.BOLD, 30));
        heading.setForeground(Color.WHITE);
        heading.setBounds(40, 57, 500, 42);
        header.add(heading);

        JLabel subtitle = new JLabel("Please provide your personal information to get started.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(220, 230, 242));
        subtitle.setBounds(42, 105, 570, 25);
        header.add(subtitle);

        JLabel applicationNo = new JLabel("APPLICATION NO.  " + random);
        applicationNo.setFont(new Font("SansSerif", Font.BOLD, 13));
        applicationNo.setForeground(Color.WHITE);
        applicationNo.setHorizontalAlignment(SwingConstants.RIGHT);
        applicationNo.setBounds(640, 28, 275, 28);
        header.add(applicationNo);

        // Main form card
        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 229, 238), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setBounds(35, 210, 875, 650);
        add(card);

        JLabel sectionTitle = new JLabel("Personal Details");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        sectionTitle.setForeground(navy);
        sectionTitle.setBounds(30, 22, 350, 32);
        card.add(sectionTitle);

        JLabel step = new JLabel("STEP 1 OF 3");
        step.setFont(new Font("SansSerif", Font.BOLD, 11));
        step.setForeground(blue);
        step.setHorizontalAlignment(SwingConstants.RIGHT);
        step.setBounds(690, 25, 140, 22);
        card.add(step);

        JPanel progressTrack = new JPanel(null);
        progressTrack.setBackground(new Color(230, 235, 242));
        progressTrack.setBounds(30, 62, 800, 5);
        JPanel progress = new JPanel();
        progress.setBackground(gold);
        progress.setBounds(0, 0, 267, 5);
        progressTrack.add(progress);
        card.add(progressTrack);

        Font labelFont = new Font("SansSerif", Font.BOLD, 13);
        int leftX = 30, rightX = 445, fieldW = 385;
        int labelH = 20, fieldH = 35;

        addFieldLabel(card, "Full Name", leftX, 88, labelFont);
        nameTextField = createTextField();
        nameTextField.setBounds(leftX, 111, fieldW, fieldH);
        card.add(nameTextField);

        addFieldLabel(card, "Father's Name", rightX, 88, labelFont);
        fnameTextField = createTextField();
        fnameTextField.setBounds(rightX, 111, fieldW, fieldH);
        card.add(fnameTextField);

        addFieldLabel(card, "Date of Birth", leftX, 163, labelFont);
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd-MM-yyyy");
        dateChooser.setFont(new Font("SansSerif", Font.PLAIN, 14));
        dateChooser.setBounds(leftX, 186, fieldW, fieldH);
        dateChooser.setBorder(BorderFactory.createLineBorder(new Color(211, 220, 231)));
        card.add(dateChooser);

        addFieldLabel(card, "Gender", rightX, 163, labelFont);
        male = createRadio("Male");
        female = createRadio("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        male.setBounds(rightX, 187, 85, 32);
        female.setBounds(rightX + 115, 187, 95, 32);
        card.add(male);
        card.add(female);

        addFieldLabel(card, "Email Address", leftX, 238, labelFont);
        emailTextField = createTextField();
        emailTextField.setBounds(leftX, 261, fieldW, fieldH);
        card.add(emailTextField);

        addFieldLabel(card, "Marital Status", rightX, 238, labelFont);
        married = createRadio("Married");
        unmarried = createRadio("Unmarried");
        other = createRadio("Other");
        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(married);
        maritalGroup.add(unmarried);
        maritalGroup.add(other);
        married.setBounds(rightX, 262, 95, 32);
        unmarried.setBounds(rightX + 105, 262, 120, 32);
        other.setBounds(rightX + 245, 262, 80, 32);
        card.add(married);
        card.add(unmarried);
        card.add(other);

        addFieldLabel(card, "Residential Address", leftX, 313, labelFont);
        anameTextField = createTextField();
        anameTextField.setBounds(leftX, 336, 800, fieldH);
        card.add(anameTextField);

        addFieldLabel(card, "City", leftX, 388, labelFont);
        cnameTextField = createTextField();
        cnameTextField.setBounds(leftX, 411, fieldW, fieldH);
        card.add(cnameTextField);

        addFieldLabel(card, "State", rightX, 388, labelFont);
        snameTextField = createTextField();
        snameTextField.setBounds(rightX, 411, fieldW, fieldH);
        card.add(snameTextField);

        addFieldLabel(card, "Pincode", leftX, 463, labelFont);
        pnameTextField = createTextField();
        pnameTextField.setBounds(leftX, 486, fieldW, fieldH);
        card.add(pnameTextField);

        JLabel note = new JLabel("Your information is used only for account application processing.");
        note.setFont(new Font("SansSerif", Font.PLAIN, 11));
        note.setForeground(new Color(112, 124, 140));
        note.setBounds(leftX, 548, 560, 22);
        card.add(note);

        next = new RoundedButton("Continue  →", blue, Color.WHITE);
        next.setFont(new Font("SansSerif", Font.BOLD, 14));
        next.setBounds(665, 540, 165, 44);
        next.addActionListener(this);
        card.add(next);

        setVisible(true);
    }

    private void addFieldLabel(JPanel parent, String text, int x, int y, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(textColor);
        label.setBounds(x, y, 350, 20);
        parent.add(label);
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setForeground(textColor);
        field.setCaretColor(blue);
        field.setBackground(new Color(252, 253, 255));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(211, 220, 231), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }

    private JRadioButton createRadio(String text) {
        JRadioButton radio = new JRadioButton(text);
        radio.setFont(new Font("SansSerif", Font.PLAIN, 13));
        radio.setForeground(textColor);
        radio.setBackground(Color.WHITE);
        radio.setFocusPainted(false);
        return radio;
    }

    private static class GradientPanel extends JPanel {
        private final Color start;
        private final Color end;

        GradientPanel(Color start, Color end) {
            this.start = start;
            this.end = end;
            setOpaque(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, start, getWidth(), getHeight(), end));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    private static class RoundedButton extends JButton {
        private final Color baseColor;

        RoundedButton(String text, Color background, Color foreground) {
            super(text);
            this.baseColor = background;
            setForeground(foreground);
            setBackground(background);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = getModel().isRollover() ? baseColor.brighter() : baseColor;
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ============================================================
    // GENERATE UNIQUE 4-DIGIT FORM NUMBER
    // ============================================================
    private long generateUniqueFormNumber() throws Exception {

        Random ran = new Random();

        conn c = new conn();

        while (true) {

            long number = 1000L + ran.nextInt(9000);

            String formno = String.valueOf(number);

            // Check signup table
            String q1 = "SELECT formno FROM signup WHERE formno = ?";
            PreparedStatement ps1 = c.c.prepareStatement(q1);

            ps1.setString(1, formno);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                rs1.close();
                ps1.close();
                continue;
            }

            rs1.close();
            ps1.close();


            // Check signuptwo table
            String q2 = "SELECT formno FROM signuptwo WHERE formno = ?";
            PreparedStatement ps2 = c.c.prepareStatement(q2);

            ps2.setString(1, formno);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                rs2.close();
                ps2.close();
                continue;
            }

            rs2.close();
            ps2.close();


            // Check signupthree table
            String q3 = "SELECT formno FROM signupthree WHERE formno = ?";
            PreparedStatement ps3 = c.c.prepareStatement(q3);

            ps3.setString(1, formno);

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                rs3.close();
                ps3.close();
                continue;
            }

            rs3.close();
            ps3.close();


            // Check login table
            String q4 = "SELECT formno FROM login WHERE formno = ?";
            PreparedStatement ps4 = c.c.prepareStatement(q4);

            ps4.setString(1, formno);

            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {
                rs4.close();
                ps4.close();
                continue;
            }

            rs4.close();
            ps4.close();


            // Number is unique
            return number;
        }
    }


    // ============================================================
    // BUTTON ACTION
    // ============================================================
    public void actionPerformed(ActionEvent ae) {

        String formno = "" + random;

        String name = nameTextField.getText().trim();
        String fname = fnameTextField.getText().trim();

        String dob = ((JTextField)
                dateChooser.getDateEditor().getUiComponent()).getText();

        String gender =
                male.isSelected() ? "male" :
                female.isSelected() ? "female" : null;

        String email = emailTextField.getText().trim();

        String marital =
                married.isSelected() ? "married" :
                unmarried.isSelected() ? "unmarried" :
                other.isSelected() ? "other" : null;

        String address = anameTextField.getText().trim();
        String city = cnameTextField.getText().trim();
        String state = snameTextField.getText().trim();
        String pin = pnameTextField.getText().trim();


        try {

            // =========================
            // VALIDATION
            // =========================

            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Name is required");
                return;
            }

            if (fname.equals("")) {
                JOptionPane.showMessageDialog(null, "Father's Name is required");
                return;
            }

            if (gender == null) {
                JOptionPane.showMessageDialog(null, "Please select gender");
                return;
            }

            if (marital == null) {
                JOptionPane.showMessageDialog(null, "Please select marital status");
                return;
            }


            // =========================
            // DATABASE CONNECTION
            // =========================

            conn c = new conn();


            // =========================
            // INSERT USING PREPARED STATEMENT
            // =========================

            String query =
                    "INSERT INTO signup " +
                    "(formno, name, fname, dob, gender, marital_status, " +
                    "address, email, state, pincode, city) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = c.c.prepareStatement(query);

            ps.setString(1, formno);
            ps.setString(2, name);
            ps.setString(3, fname);
            ps.setString(4, dob);
            ps.setString(5, gender);
            ps.setString(6, marital);
            ps.setString(7, address);
            ps.setString(8, email);
            ps.setString(9, state);
            ps.setString(10, pin);
            ps.setString(11, city);

            ps.executeUpdate();


            JOptionPane.showMessageDialog(
                    null,
                    "Record Saved Successfully!\n\nApplication Form No: "
                            + formno
            );


            // =========================
            // OPEN PAGE 2
            // =========================

            new Signuptwo(formno);

            setVisible(false);


        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database Error:\n" + e.getMessage()
            );
        }
    }


    public static void main(String args[]) {
        new SignupOne();
    }
}