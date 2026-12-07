package com;

import javax.swing.*;
import java.awt.event.*;

public class PasswordFieldExample {
    public static void main(String args[]) {

        JFrame f1 = new JFrame("Password Field");

        JLabel label = new JLabel();
        label.setBounds(20, 160, 250, 30);

        JPasswordField value = new JPasswordField();
        value.setBounds(100, 75, 100, 30);

        JLabel l1 = new JLabel("UserName:");
        l1.setBounds(20, 20, 80, 30);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(20, 75, 80, 30);

        JTextField text = new JTextField();
        text.setBounds(100, 20, 100, 30);

        JButton b1 = new JButton("Login");
        b1.setBounds(100, 120, 80, 30);

        
        f1.add(l1);
        f1.add(l2);
        f1.add(text);
        f1.add(value);
        f1.add(b1);
        f1.add(label);

        f1.setSize(300, 300);
        f1.setLayout(null);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setVisible(true);

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String data = "UserName: " + text.getText();
                data += "  Password: " + new String(value.getPassword());
                label.setText(data);
            }
        });
    }
}
