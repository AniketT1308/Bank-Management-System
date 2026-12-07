package com;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class EmployeeLogin {

    JLabel l2, l3;
    JTextField t2;
    JPasswordField t3; // use JPasswordField for password
    JButton b1, b2;
    JFrame frameobj;

    EmployeeLogin() {
        // Create the frame
        frameobj = new JFrame("Employee Login");
        frameobj.setSize(500, 500);
        frameobj.setLayout(null);
        frameobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Username label and text field
        l2 = new JLabel("Username:");
        l2.setBounds(30, 70, 100, 30);
        frameobj.add(l2);

        t2 = new JTextField();
        t2.setBounds(140, 70, 120, 30);
        frameobj.add(t2);

        // Password label and password field
        l3 = new JLabel("Password:");
        l3.setBounds(30, 110, 100, 30);
        frameobj.add(l3);

        t3 = new JPasswordField();
        t3.setBounds(140, 110, 120, 30);
        frameobj.add(t3);

        // Login button
        b1 = new JButton("Login");
        b1.setBounds(50, 190, 100, 30);
        frameobj.add(b1);

        // Cancel button
        b2 = new JButton("Cancel");
        b2.setBounds(160, 190, 100, 30);
        frameobj.add(b2);

        // Login button action
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = t2.getText().trim();
                String password = new String(t3.getPassword()).trim();

                // Check if username or password is empty
                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(frameobj,
                            "Username and Password are compulsory to login",
                            "Login Error",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return; // stop processing
                }

                // Validate login with database
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/aniket",
                            "root",
                            "ani@123"
                    );

                    PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM empl3 WHERE username=? AND password=?"
                    );
                    ps.setString(1, username);
                    ps.setString(2, password);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(frameobj, "Successfully Logged In");
                        frameobj.dispose();

                        // Open Employee Dashboard and pass the username
                        new EmployeeDashBoard();
                    } else {
                        JOptionPane.showMessageDialog(frameobj, "Invalid Username or Password",
                                "Login Failed", JOptionPane.ERROR_MESSAGE);
                    }

                    con.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frameobj, "Error: " + ex.getMessage());
                }
            }
        });

        // Cancel button action
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frameobj.dispose();
            }
        });

        frameobj.setVisible(true);
    }
//
//    public static void main(String[] args) {
//        new EmployeeLogin();
//    }
}
