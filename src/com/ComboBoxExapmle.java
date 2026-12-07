package com;
import javax.swing.*;
import java.awt.event.*;

public class ComboBoxExapmle {
	JFrame f1;
	JButton b1;
	ComboBoxExapmle()
	{
		f1 = new JFrame("ComboBoxExxample");
		final JLabel label = new JLabel();
		label.setHorizontalAlignment(JLabel.CENTER);
		label.setSize(400,100);
		 b1 = new JButton("show");
		 b1.setBounds(200, 100, 75, 20);
		 String languages[]= {"c","c++","java","PHP"};
		 final JComboBox cb = new JComboBox(languages);
		 cb.setBounds(50, 100, 90, 20);
		 f1.add(cb);
		 f1.add(label);  
		 f1.add(b1);
		 
		
		f1.setLayout(null);
		f1.setSize(350,300);
		f1.setVisible(true);
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				String data = "Programming Language Selected:"+cb.getItemAt(cb.getSelectedIndex());
				label.setText(data);
				
				
			}
		});
		
		
	}
	public static void main(String args[])
	{
		new ComboBoxExapmle();
	}

}
