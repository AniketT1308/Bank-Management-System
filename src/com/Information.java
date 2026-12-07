package com;

import javax.swing.*;
import java.awt.event.*;
//database conectivity
import java.sql.*;
public class Information implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3, t4;
    JButton b1,b2,b3,b4;
   Connection con;
   PreparedStatement ps;
   ResultSet rs;
    JFrame frameobj;
    
    Information() {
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

        l2 = new JLabel(" Name:");
        l2.setBounds(30, 70, 100, 30);
        frameobj.add(l2);

        t2 = new JTextField();
        t2.setBounds(140, 70, 120, 30);
        frameobj.add(t2);

        l3 = new JLabel("Department:");
        l3.setBounds(30, 110, 100, 30);
        frameobj.add(l3);

        t3 = new JTextField();
        t3.setBounds(140, 110, 120, 30);
        frameobj.add(t3);

        l4 = new JLabel("Salary:");
        l4.setBounds(30, 150, 100, 30);
        frameobj.add(l4);

        t4 = new JTextField();
        t4.setBounds(140, 150, 120, 30);
        frameobj.add(t4);

      

    

        b1 = new JButton("Submit");
        b1.setBounds(60, 200, 100, 30);
        frameobj.add(b1);
        
        
        b2 = new JButton("Update");
        b2.setBounds(160, 200, 100, 30);
        frameobj.add(b2);
        
        
        b3 = new JButton("Delete");
        b3.setBounds(260, 200, 100, 30);
        frameobj.add(b3);
        
        b4 = new JButton("View");
        b4.setBounds(360, 200, 100, 30);
        frameobj.add(b4);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        frameobj.setVisible(true);
    }
    
    //connecttivity with Mysql
    public void actionPerformed(ActionEvent e)
    {
    	int eid,esal;
    	String enm,edept;
    	 
    	if(e.getSource()==b1)
    	{
    		try
    		{
    			eid=Integer.parseInt(t1.getText());
    	         enm=t2.getText();
    	         edept=t3.getText();
    	         esal=Integer.parseInt(t4.getText());
    	        
    	ps=	con.prepareStatement("insert into emp values(?,?,?,?)");
    	ps.setInt(1, eid);
    	ps.setString(2, enm);
    	ps.setString(3, edept);
    	ps.setInt(4, esal);
    	ps.executeUpdate();
    	JOptionPane.showConfirmDialog(frameobj, "data saved");
    		}
    		catch(Exception e1)
    		{
    			JOptionPane.showConfirmDialog(frameobj, ""+e1);
    	    	
    		}
    	}
    	//update query with using mysql
    	if(e.getSource()==b2)
    	{
    		try
    		{
    			eid=Integer.parseInt(t1.getText());
    	         enm=t2.getText();
    	         edept=t3.getText();
    	         esal=Integer.parseInt(t4.getText());
    	        
    	ps=	con.prepareStatement("update  emp set name=?,dept=?,salary=? where id=?");
    	
    	ps.setString(1, enm);
    	ps.setString(2, edept);
    	ps.setInt(3, esal);
    	ps.setInt(4, eid);
    	ps.executeUpdate();
    	JOptionPane.showConfirmDialog(frameobj, "data update");
    		}
    		catch(Exception e1)
    		{
    			JOptionPane.showConfirmDialog(frameobj, ""+e1);
    	    	
    		}
    	}
    	//delete query using Mysql
    	
    	if(e.getSource()==b3)
    	{
    		try
    		{
    			eid=Integer.parseInt(t1.getText());
    	        
    	ps=	con.prepareStatement("delete from emp where id=?");
    	ps.setInt(1, eid);
    	ps.executeUpdate();
    	JOptionPane.showConfirmDialog(frameobj, "data delete");
    		}
    		catch(Exception e1)
    		{
    			JOptionPane.showConfirmDialog(frameobj, ""+e1);
    	    	
    		}
    	}
    	
    	//view query using mysql
    	if(e.getSource()==b4)
    	{
    		try
    		{
    			eid=Integer.parseInt(t1.getText());
    	        
    	ps=	con.prepareStatement("select * from emp where id=?");
    	ps.setInt(1, eid);
    	rs=ps.executeQuery();
    	while(rs.next())
    	{
    		t2.setText(rs.getString(2));
    		t3.setText(rs.getString(3));
    		t4.setText(rs.getString(4));
    	}
    		}
    		catch(Exception e1)
    		{
    			JOptionPane.showConfirmDialog(frameobj, ""+e1);
    	    	
    		}
    	}
    }

    public static void main(String[] args) {
        new Information();
    }
}
