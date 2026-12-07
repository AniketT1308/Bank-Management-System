package com;
import java.awt.Font;

import javax.swing.*;

public class Example2 extends JFrame {
	JLabel l1,l2,l3,l4;
	JTextField t1,t2,t3,t4;
	JButton b1;
	JFrame frameobj;
	Example2()
	{
		frameobj=new JFrame ();
		frameobj.setLayout(null);
		frameobj.setSize(500,500);
		
		frameobj.setVisible(true);
		
		
        
		l1 = new JLabel("NAME:");
		l1.setBounds(10,20,50,30);
		frameobj.add(l1);
		t1 = new JTextField();
		t1.setBounds(80, 25, 150, 30);
		frameobj.add(t1);
		
		
		l1 = new JLabel("Email:");
		l1.setBounds(10,50,50,30);
		frameobj.add(l1);
		t1 = new JTextField();
		t1.setBounds(80,60, 150, 30);
		frameobj.add(t1);
		
		
		l1 = new JLabel("Phone:");
		l1.setBounds(10,90,50,30);
		frameobj.add(l1);
		t1 = new JTextField();
		t1.setBounds(80,95, 150, 30);
		frameobj.add(t1);
		
		
		l1 = new JLabel("City:");
		l1.setBounds(10,120,50,30);
		frameobj.add(l1);
		t1 = new JTextField();
		t1.setBounds(80, 130, 150, 30);
		frameobj.add(t1);
		
		
		
		
	}
	public static void main(String args[])
	{
		new Example2();
	}

}
