package com;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewEmployee {

    JFrame frame;
    JTable table;
    DefaultTableModel model;

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    ViewEmployee() {

        frame = new JFrame("Employee Details");
        frame.setSize(700, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"ID", "Username", "Contact", "Task"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        frame.add(new JScrollPane(table));

        loadData();

        frame.setVisible(true);
    }

    private void loadData() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/aniket",
                    "root",
                    "ani@123"
            );

            ps = con.prepareStatement(
                    "SELECT id, username, contact, task FROM empl3"
            );

            rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("contact"),
                        rs.getString("task")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ViewEmployee();
    }
}
