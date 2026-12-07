package com;
import java.awt.*;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class PanelExample extends JFrame {
	PanelExample()
	{
		JFrame f1 = new JFrame("Panel Example");
		JPanel panel = new JPanel();
	    panel.setBounds(40, 80, 200, 200);
	    panel.setBackground(Color.gray);
	    JButton b1 = new JButton("Button 1");
	    b1.setBounds(50, 100, 80, 30);
	    b1.setBackground(Color.yellow);
	    JButton b2 = new JButton("Button 2");
	    b2.setBounds(100, 100, 80, 30);
	    b2.setBackground(Color.green);
	    panel.add(b1);
	    panel.add(b2);
	    f1.add(panel);
	    f1.setSize(400,400);
	    f1.setLayout(null);
	    f1.setVisible(true);
	    
	}
	public static void main (String args[])
	{
		new PanelExample();
	}

}
