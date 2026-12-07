package com;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class HRDashBoard extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4;

    HRDashBoard() {
        setTitle("Employee Dashboard");
        setLayout(null);
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        b1 = new JButton("Add Employee");
        b1.setBounds(50, 100, 150, 30);
        add(b1);

        b2 = new JButton("Edit");
        b2.setBounds(50, 150, 150, 30);
        add(b2);

        b3 = new JButton("Remove");
        b3.setBounds(50, 190, 150, 30);
        add(b3);

        b4 = new JButton("View Employee");
        b4.setBounds(50, 230, 150, 30);
        add(b4);

        // add action listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b1) {
            setVisible(false);
            new TableEmployee();   // opens Add Employee form
        } 
        else if (ae.getSource() == b2) 
        {
        	setVisible(false);
        	new EditEmployee();
           
        } 
        else if (ae.getSource() == b3) {
            JOptionPane.showMessageDialog(this, "Remove Employee Clicked");
        } 
        else if (ae.getSource() == b4) {
        	setVisible(false);
        	new ViewEmployee();
           
        }
    }

    public static void main(String[] args) {
        new HRDashBoard();
    }
}
