package com;
import javax.swing.*;
import java.awt.*;

public class UserForm  extends JFrame{
	JLabel l1,l2,l3,l4;
	JTextField t1,t2,t3,t4;;
	JFrame frameobj;
	UserForm()
	{
		frameobj=new JFrame ();
		frameobj.setLayout(null);
		frameobj.setSize(500,500);
		
		frameobj.setVisible(true);
		
		
		JLabel text = new JLabel("UserForm");
        text.setFont(new Font("Osward", Font.BOLD, 20));
        text.setBounds(5, 5, 400, 40);
        frameobj.add(text);

		
		
		l1=new JLabel("ID");
		l1.setBounds(10,30,50, 30);
		t1=new JTextField();
		t1.setBounds(80,30,100, 30);
		frameobj.add(l1);
		frameobj.add(t1);
	
		l2=new JLabel("Name");
		l2.setBounds(10,50,50, 30);
		t2=new JTextField();
		t2.setBounds(80,60,100, 30);
		frameobj.add(l2);
		frameobj.add(t2);
		
		l3=new JLabel("DOB");
		l3.setBounds(10,90,50, 30);
		t3=new JTextField();
		t3.setBounds(80,100,100, 30);
		frameobj.add(l3);
		frameobj.add(t3);
		
		l4=new JLabel("Email");
		l4.setBounds(10,120,50, 30);
		t4=new JTextField();
		t4.setBounds(80,130,100, 30);
		frameobj.add(l4);
		frameobj.add(t4);
		
		JButton b1 = new JButton("Save");
		b1.setBounds(10, 170, 150, 30);
		frameobj.add(b1);
		
		
		
	}
	public static void main(String args[])
	{
		new UserForm();
	}

}
