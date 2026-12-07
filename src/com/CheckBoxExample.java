package com;
import javax.swing.*;
import java.awt.event.*;

public class CheckBoxExample extends JFrame implements ActionListener {
	JLabel l1;
	JCheckBox cb1,cb2,cb3;
	JButton b1;
	CheckBoxExample()
	{
		l1 = new JLabel("Food Ordering System");
		l1.setBounds(50,50,300,20);
		cb1 = new JCheckBox ("pizza @100");
		cb1.setBounds(100,100,150,20);
		
		cb2 = new JCheckBox ("Burger @100");
		cb2.setBounds(100,150,150,20);
		
		cb3 = new JCheckBox(" Tea @100");
		cb3.setBounds(100,200,150,20);
		
		b1 = new JButton("Order:");
		b1.setBounds(100, 250, 80, 30);
		b1.addActionListener(this);
		add(l1);
		add(cb1);
		add(cb2);
		add(cb3);
		add(b1);
		setSize(400,400);
		setLayout(null);
		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		float amount=0;
		String msg="";
		if(cb1.isSelected())
		{
			amount+=100;
			msg="pizza:100\n";

			}
		if(cb2.isSelected())
		{
			amount+=100;
			msg="Burger:100\n";

			}
		if(cb3.isSelected())
		{
			amount+=100;
			msg="Tea:100\n";

			}
		msg+="---------\n";
		JOptionPane.showMessageDialog(this,msg+"Total:+amount");
	}
	public static void main(String args[])
	{
		new CheckBoxExample();
	}
	
	

}
