package com;
import javax.swing.*;
import java.awt.*;

public class FlowLayoutPract extends JFrame {
	JLabel l1,l3,l2;
	public FlowLayoutPract()
	{
		setLayout(new FlowLayout ());
		setSize(500,500);
		setVisible(true);
		l1=new JLabel("First");
		l1.setBackground(Color.gray);
		l1.setForeground(Color.red); 
		l1.setFont(new Font("Arial",Font.BOLD,23));
		l2=new JLabel("Second");
		l3=new JLabel("Third");
		add(l1);
		add(l2);
		add(l3);
	}
	public static void main (String args[])
	{
		new FlowLayoutPract();
	}

}
