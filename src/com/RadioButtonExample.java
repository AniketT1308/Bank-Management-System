package com;
import javax.swing.*;
import java.awt.event.*;

public class RadioButtonExample  extends JFrame implements ActionListener{
	JRadioButton r1,r2;
	JButton b1;
	RadioButtonExample()
	{
		r1 = new JRadioButton("male");
		r1.setBounds(100,50,100,30);
		
		r2 = new JRadioButton("female");
		r2.setBounds(100,100,100,30);
		
		ButtonGroup bg = new ButtonGroup();
		bg.add(r1);
		bg.add(r2);
		b1 = new JButton("Click");
		b1.setBounds(100, 150, 80, 30);
		b1.addActionListener(this);
		add(r1);
		add(r2);
		add(b1);
		setSize(300,300);
		setLayout(null);
		setVisible(true);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(r1.isSelected())
		{
			JOptionPane.showMessageDialog(this,"you are male");
		}
		if(r2.isSelected())
		{
			JOptionPane.showMessageDialog(this,"you are female");
		}
		// TODO Auto-generated method stub
		
	}
	public static void main(String args[])
	{
		new RadioButtonExample();
	}
	
	

}
