package icon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class Transaction extends JFrame implements ActionListener {

    JButton deposit, withdraw, miniStatement, pinChange, fastCash, balanceEnquiry, exit;
    String pin;

    public Transaction(String pin) {
        this.pin = pin;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== Load ATM background image safely =====
        URL imgURL = Transaction.class.getResource("/icon/atm.jpg");
        JLabel image;

        if (imgURL == null) {
            JOptionPane.showMessageDialog(
                this,
                "atm.jpg not found! Put image in resources/icon folder",
                "Image Error",
                JOptionPane.ERROR_MESSAGE
            );
            image = new JLabel();
            image.setBackground(Color.BLACK);
            image.setOpaque(true);
        } else {
            ImageIcon i1 = new ImageIcon(imgURL);
            Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
            ImageIcon i3 = new ImageIcon(i2);
            image = new JLabel(i3);
        }

        image.setBounds(0, 0, 900, 900);
        add(image);

        // ===== Instruction text =====
        JLabel text = new JLabel("Please select your transaction");
        text.setBounds(210, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        // ===== Buttons =====
        deposit = createButton("Deposit", 170, 415, image);
        withdraw = createButton("Withdraw", 355, 415, image);
        fastCash = createButton("Fast Cash", 170, 450, image);
        miniStatement = createButton("Mini Statement", 355, 450, image);
        pinChange = createButton("PIN Change", 170, 485, image);
        balanceEnquiry = createButton("Balance Enquiry", 355, 485, image);
        exit = createButton("Exit", 355, 520, image);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    // Helper method to create buttons
    private JButton createButton(String text, int x, int y, JLabel image) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 30);
        btn.addActionListener(this);
        image.add(btn);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == exit) {
            System.exit(0);
        }
        else if (ae.getSource() == deposit) {
            setVisible(false);
            new Deposit(pin);
        }
        else if (ae.getSource() == withdraw) {
            setVisible(false);
            new Withdraw(pin);
        }
        else if (ae.getSource() == fastCash) {
            setVisible(false);
            new FastCash(pin);
        }
        else if (ae.getSource() == miniStatement) {
            new MiniStatement(pin);
        }
        else if (ae.getSource() == pinChange) {
            setVisible(false);
            new PinChange(pin);
        }
        else if (ae.getSource() == balanceEnquiry) {
            new BalanceEnquiry(pin);
        }
    }

    // ===== Inner pages =====
    class Deposit extends JFrame { Deposit(String pin) { openPage("Deposit Page", pin); } }
    class Withdraw extends JFrame { Withdraw(String pin) { openPage("Withdraw Page", pin); } }
    class FastCash extends JFrame { FastCash(String pin) { openPage("Fast Cash Page", pin); } }
    class MiniStatement extends JFrame { MiniStatement(String pin) { openPage("Mini Statement Page", pin); } }
    class PinChange extends JFrame { PinChange(String pin) { openPage("PIN Change Page", pin); } }
    class BalanceEnquiry extends JFrame { BalanceEnquiry(String pin) { openPage("Balance Enquiry Page", pin); } }

    // Generic page opener
    private void openPage(String title, String pin) {
        JFrame frame = new JFrame(title);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        JLabel label = new JLabel(title + " (PIN: " + pin + ")", SwingConstants.CENTER);
        label.setFont(new Font("System", Font.BOLD, 16));
        frame.add(label);
        frame.setVisible(true);
    }

    // ===== Main method for testing =====
    public static void main(String[] args) {
        new Transaction("1234"); // Example PIN
    }
}
