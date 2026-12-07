package com;

import javax.swing.*;
import java.awt.event.*;

public class Exmple extends JFrame {

    JLabel l1, l2, result;
    JTextField t1, t2;
    JButton b1, b2, b3, b4;
    JFrame frameobj;

    Exmple() {

        frameobj = new JFrame("Calculator");
        frameobj.setLayout(null);
        frameobj.setSize(350, 350);
        frameobj.setVisible(true);
        

        l1 = new JLabel("Enter number:");
        l1.setBounds(30, 30, 100, 30);
        frameobj.add(l1);

        t1 = new JTextField();
        t1.setBounds(140, 30, 120, 30);
        frameobj.add(t1);

        l2 = new JLabel("Enter number:");
        l2.setBounds(30, 70, 100, 30);
        frameobj.add(l2);

        t2 = new JTextField();
        t2.setBounds(140, 70, 120, 30);
        frameobj.add(t2);

        b1 = new JButton("Add");
        b1.setBounds(30, 120, 120, 30);
        frameobj.add(b1);

        b2 = new JButton("Subtract");
        b2.setBounds(160, 120, 120, 30);
        frameobj.add(b2);

        b3 = new JButton("Multiply");
        b3.setBounds(30, 160, 120, 30);  
        frameobj.add(b3);

        b4 = new JButton("Divide");
        b4.setBounds(160, 160, 120, 30);
        frameobj.add(b4);

        result = new JLabel("Result:");
        result.setBounds(30, 210, 250, 30);
        frameobj.add(result);

        // action listener event
        b1.addActionListener(e -> calculate('+'));
        b2.addActionListener(e -> calculate('-'));
        b3.addActionListener(e -> calculate('*'));
        b4.addActionListener(e -> calculate('/'));
    }

    void calculate(char op) {
        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double res = 0;

            switch (op) {
                case '+': res = a + b; break;
                case '-': res = a - b; break;
                case '*': res = a * b; break;
                case '/': res = a / b; break;
            }

            result.setText("Result: " + res);
        } catch (Exception ex) {
            result.setText("Please enter valid numbers");
        }
    }

    public static void main(String[] args) {
        new Exmple();
    }
}
