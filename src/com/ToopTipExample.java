package com;
import javax.swing.*;


public class ToopTipExample {
	public static void main(String args[])
	{
		JFrame f1 = new JFrame("Passsword Field  Example");
		JPasswordField value = new JPasswordField();
		value.setBounds(100, 100, 100, 30);
		value.setToolTipText("enter your password");
		JLabel l1 = new JLabel("password");
		l1.setBounds(20, 100, 80, 30);
		f1.add(value);
		f1.add(l1);
		f1.setSize(300,300);
		f1.setLayout(null);
		f1.setVisible(true);
	}

}
