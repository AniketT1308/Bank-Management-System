package com;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class HRFrom implements ActionListener {

    JButton b1, b2;
    JFrame frameobj;

    HRFrom() {
        frameobj = new JFrame("First Page");
        frameobj.setSize(400, 400);
        frameobj.setLayout(null);
        frameobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        b1 = new JButton("HR");
        b1.setBounds(20, 50, 100, 30);
        frameobj.add(b1);

        b2 = new JButton("Employee");
        b2.setBounds(20, 90, 100, 30);
        frameobj.add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        frameobj.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            frameobj.dispose(); // close first page
            new Registration().setVisible(true); // open Registration (HR page)
        } 
        else if (ae.getSource() == b2) {
            frameobj.dispose(); // close first page
            new EmployeeLogin(); // open Employee login page
        }
    }

    public static void main(String[] args) {
        new HRFrom();
    }
}
