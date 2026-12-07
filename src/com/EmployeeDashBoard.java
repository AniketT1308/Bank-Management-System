package com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class EmployeeDashBoard {

    JFrame frame;
    JTable table;
    DefaultTableModel model;

    EmployeeDashBoard() {
        frame = new JFrame("Employee Dashboard");
        frame.setSize(900, 400); // wide enough for all columns
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Columns
        String[] columns = {"ID", "Username", "Contact", "LogIN", "LogOut", "WeeklyOff","Task"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setAutoCreateRowSorter(true);

        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();

        frame.setVisible(true);
    }

    private void loadData() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/aniket",
                    "root",
                    "ani@123");
                 PreparedStatement ps = con.prepareStatement(
                         "SELECT id, username, contact, LogINTime, logOutTime, weeklyoff ,Task FROM empl3");
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("contact"),
                          
                            rs.getString("LogINTime"),
                            rs.getString("logOutTime"),
                            rs.getString("weeklyoff"),
                            rs.getString("Task")
                    });
                }

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new EmployeeDashBoard();
    }
}
