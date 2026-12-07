package com;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Border implements ActionListener {
	JFrame f;
	JButton b1,b2,b3,b4,b5;
	
	Border()
	{
		f =new JFrame();
		 b1 = new JButton("NORTH");
		 b2 = new JButton("SOUTH");
		 b3 = new JButton("EAST");
		 b4 = new JButton("WEST");
		 b5 = new JButton("CENTER");
		f.add(b1,BorderLayout.NORTH);
		f.add(b2,BorderLayout.SOUTH);
		f.add(b3,BorderLayout.EAST);
		f.add(b4,BorderLayout.WEST);
		f.add(b5,BorderLayout.CENTER);
		f.setSize(300,300);
		f.setVisible(true);
		b1.addActionListener(this);
		b2.addActionListener(this);
		b3.addActionListener(this);
		b4.addActionListener(this);
		b5.addActionListener(this);
	}
	public static void main (String args[])
	{
		new Border();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==b1)
		{
			b1.setBackground(Color.red);
		}
	}

}
