package com;

import javax.swing.*;
import java.awt.event.*;

public class addition extends JFrame {

    JLabel l1, l2, result;
    JTextField t1, t2;
    JButton b1;

    addition() {
        setLayout(null);
        setSize(400, 300);

        l1 = new JLabel("First No:");
        l1.setBounds(30, 50, 80, 30);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(120, 50, 100, 30);
        add(t1);

        l2 = new JLabel("Second No:");
        l2.setBounds(30, 90, 80, 30);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(120, 90, 100, 30);
        add(t2);

        b1 = new JButton("Add");
        b1.setBounds(120, 130, 100, 30);
        add(b1);

        result = new JLabel("Result:");
        result.setBounds(30, 170, 200, 30);
        add(result);

        // Button click action
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());
                int sum = a + b;
                result.setText("Result: " + sum);
            }
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new addition();
    }
}
