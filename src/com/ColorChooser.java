package com;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;


public class ColorChooser extends JFrame   {
	JFrame f;
	JButton b1;
	JTextArea t1;
	ColorChooser()
	{
		f  = new JFrame("Color Chooser");
		b1 = new JButton("pad Color");
		b1.setBounds(200, 250, 300, 200);
		t1 = new JTextArea();
		t1.setBounds(10, 10, 300, 200);
		f.add(b1);
		f.add(t1);
		f.setLayout(null);
		f.setSize(400,400);
		f.setVisible(true);
		b1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Color c = JColorChooser.showDialog(new ColorChooser(), "color chosse", Color.cyan);
				t1.setBackground(c);
				// TODO Auto-generated method stub
				
			}
		});
		
	
	}
	public static void main(String arhs[])
	{
		new ColorChooser();
	}

	
		
	}


