package com;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Registration extends JFrame implements ActionListener {

    JLabel l2, l3, l4;
    JTextField t2, t4;
    JPasswordField t3;
    JButton b1;

    Registration() {
        setTitle("Registration HR");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l2 = new JLabel("User Name:");
        l2.setBounds(30, 70, 100, 30);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(140, 70, 120, 30);
        add(t2);

        l3 = new JLabel("Password:");
        l3.setBounds(30, 110, 100, 30);
        add(l3);

        t3 = new JPasswordField();
        t3.setBounds(140, 110, 120, 30);
        add(t3);

        l4 = new JLabel("Email:");
        l4.setBounds(30, 150, 100, 30);
        add(l4);

        t4 = new JTextField();
        t4.setBounds(140, 150, 120, 30);
        add(t4);

        b1 = new JButton("Login");
        b1.setBounds(50, 190, 100, 30);
        add(b1);

       
        b1.addActionListener(this);
       

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            setVisible(false);
            new HRDashBoard();
        } 
       
        
    }

    public static void main(String[] args) {
        new Registration();
    }
}
