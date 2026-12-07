package com;
import java.awt.*;
import javax.swing.*;

public class NullLayoutExample {
	JFrame frameobj;
	NullLayoutExample()
	{
		frameobj = new JFrame();
		frameobj.setLayout(null);
		JButton b1 = new JButton("1");
		b1.setBounds(10, 20, 60, 80);
		JButton b2 = new JButton("2");
		b2.setBounds(30, 40, 100, 180);
		JButton b3 = new JButton("3");
		b3.setBounds(10, 20, 120, 190);
		JButton b4 = new JButton("4");
		b4.setBounds(10, 20, 140, 200);
		JButton b5 = new JButton("5");
		b5.setBounds(10, 30, 70, 880);
		JButton b6 = new JButton("6");
		b6.setBounds(10, 20, 60, 80);
		JButton b7 = new JButton("7");
		b7.setBounds(10,20, 60, 80);
		JButton b8 = new JButton("8");
		b8.setBounds(10, 20, 60, 80);
		JButton b9 = new JButton("9");
		b1.setBounds(10, 20, 60, 80);
		JButton b10 = new JButton("10");
		b10.setBounds(20, 30, 70, 90);
		frameobj.add(b1);
		frameobj.add(b2);
		frameobj.add(b3);
		frameobj.add(b4);
		frameobj.add(b5);
		frameobj.add(b6);
		frameobj.add(b7);
		frameobj.add(b8);
		frameobj.add(b9);
		frameobj.add(b10);
		frameobj.setSize(300,300);
		frameobj.setVisible(true);
	}
	public static void main(String args[])
	{
		new NullLayoutExample();
	}

}
