package com;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class EditEmployee {

    JLabel l2, l3;
    JTextField t2, t3;
    JButton b1;
    JFrame frameobj;

    Connection con;
    PreparedStatement ps;

    EditEmployee() {
        frameobj = new JFrame("Edit Employee Task");
        frameobj.setLayout(null);
        frameobj.setSize(400, 300);
        frameobj.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        l2 = new JLabel("Employee ID:");
        l2.setBounds(30, 50, 100, 30);
        frameobj.add(l2);

        t2 = new JTextField();
        t2.setBounds(140, 50, 120, 30);
        frameobj.add(t2);

        l3 = new JLabel("Task:");
        l3.setBounds(30, 100, 100, 30);
        frameobj.add(l3);

        t3 = new JTextField();
        t3.setBounds(140, 100, 120, 30);
        frameobj.add(t3);

        b1 = new JButton("Save");
        b1.setBounds(50, 160, 100, 30);
        frameobj.add(b1);

        // Action when Save button is clicked
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveTaskToDatabase();
            }
        });

        frameobj.setVisible(true);
    }

    private void saveTaskToDatabase() {
        try {
            int id = Integer.parseInt(t2.getText());
            String task = t3.getText();

            // Connect to database
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/aniket", "root", "ani@123");

            // Update task in the table for the given employee ID
            String sql = "UPDATE empl3 SET task=? WHERE id=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, task);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(frameobj, "Task saved successfully!");
            } else {
                JOptionPane.showMessageDialog(frameobj, "Employee ID not found.");
            }

            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frameobj, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new EditEmployee();
    }
}
