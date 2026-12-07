package com;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.*;

public class TableEmployee implements ActionListener {
	 JLabel l1, l2, l3, l4,l5,l6,l7,l8;
	 JTextField t1, t2, t3, t4,t5,t6,t7,t8;
	 JButton b1,b2;
	 Connection con;
	   PreparedStatement ps;
	   ResultSet rs;
	    JFrame frameobj;
	    TableEmployee()
	    {
	    	try
	    	{
	    		frameobj = new JFrame("Information Form");
	            
	    		Class.forName("com.mysql.cj.jdbc.Driver");
	    		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/aniket","root","ani@123");
	    		
	    	}
	    	//form create
	    	catch(Exception e)
	    	{
	    		JOptionPane.showConfirmDialog(frameobj, ""+e);
	    	}
	        frameobj.setLayout(null);
	        frameobj.setSize(500, 500);

	        l1 = new JLabel("ID:");
	        l1.setBounds(30, 30, 100, 30);
	        frameobj.add(l1);

	        t1 = new JTextField();
	        t1.setBounds(140, 30, 120, 30);
	        frameobj.add(t1);

	        l2 = new JLabel(" UserName:");
	        l2.setBounds(30, 70, 100, 30);
	        frameobj.add(l2);

	        t2 = new JTextField();
	        t2.setBounds(140, 70, 120, 30);
	        frameobj.add(t2);

	        l3 = new JLabel("Password:");
	        l3.setBounds(30, 110, 100, 30);
	        frameobj.add(l3);

	        t3 = new JTextField();
	        t3.setBounds(140, 110, 120, 30);
	        frameobj.add(t3);

	        l4 = new JLabel("Constact:");
	        l4.setBounds(30, 150, 100, 30);
	        frameobj.add(l4);

	        t4 = new JTextField();
	        t4.setBounds(140, 150, 120, 30);
	        frameobj.add(t4);
	        
	        
	        l5 = new JLabel("LogIn:");
	        l5.setBounds(30, 190, 100, 30);
	        frameobj.add(l5);

	        t5 = new JTextField();
	        t5.setBounds(140, 190, 120, 30);
	        frameobj.add(t5);
	        
	        
	        l6 = new JLabel("LogOut :");
	        l6.setBounds(30, 230, 100, 30);
	        frameobj.add(l6);

	        t6 = new JTextField();
	        t6.setBounds(140, 230, 120, 30);
	        frameobj.add(t6);
	        
	        
	        l7 = new JLabel("Weekly Off:");
	        l7.setBounds(30, 270, 100, 30);
	        frameobj.add(l7);

	        t7 = new JTextField();
	        t7.setBounds(140, 270, 120, 30);
	        frameobj.add(t7);
	        
	        
	        l8 = new JLabel("Task :");
	        l8.setBounds(30, 320, 100, 30);
	        frameobj.add(l8);

	        t8 = new JTextField();
	        t8.setBounds(140, 320, 120, 30);
	        frameobj.add(t8);
	        
	        
	        

	      

	    

	        b1 = new JButton("Save");
	        b1.setBounds(60, 350, 100, 30);
	        frameobj.add(b1);
	        
	        
	        b2 = new JButton("Back");
	        b2.setBounds(160, 350, 100, 30);
	        frameobj.add(b2);
	        
	        
	        b1.addActionListener(this);
	        

	        frameobj.setVisible(true);
	    }
	    
	    //connecttivity with Mysql
	    public void actionPerformed(ActionEvent e) {

	        if (e.getSource() == b1) {
	            try {
	                int eid = Integer.parseInt(t1.getText());
	                String eUN = t2.getText();
	                String epass = t3.getText();
	                String econt = t4.getText();
	                String eLogInTime = t5.getText();
	                String eLogOutTime = t6.getText();
	                String eweeklyoff = t7.getText();
	                String etask = t8.getText();


	                ps = con.prepareStatement(
	                    "INSERT INTO empl3 (id, username, password, contact, LogINTime, logOutTime, weeklyoff,Task) VALUES (?,?,?,?,?,?,?,?)"
	                );

	                ps.setInt(1, eid);
	                ps.setString(2, eUN);
	                ps.setString(3, epass);
	                ps.setString(4, econt);
	                ps.setString(5, eLogInTime);
	                ps.setString(6, eLogOutTime);
	                ps.setString(7, eweeklyoff);
	                ps.setString(8,etask);

	                ps.executeUpdate();

	                JOptionPane.showMessageDialog(frameobj, "Data Saved Successfully");
	                

	            }
	            
	            
	            
	            catch (Exception ex) {
	                JOptionPane.showMessageDialog(frameobj, ex.getMessage());
	            }
	        }
	    }

	    public static void main (String args[])
	    {
	    	new TableEmployee();
	    }
	    

}
