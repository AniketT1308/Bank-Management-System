package com;
import javax.swing.*;


public class TabbPanExample {
	JFrame f1;
	TabbPanExample()
	{
		f1 = new JFrame();
		JTextArea t1 = new JTextArea(200,200);
		JPanel p1 = new JPanel();
		p1.add(t1);
		JPanel p2 = new JPanel();
		JPanel p3 = new JPanel();
		JTabbedPane tb = new JTabbedPane();
		tb.setBounds(50,50,200,200);
		tb.add("main",p1);
		tb.add("visite",p2);
		tb.add("help",p3);
		f1.add(tb);
		f1.setSize(400,400);
		f1.setLayout(null);
		f1.setVisible(true);
	}
	public static void main(String args[])
	{
		new TabbPanExample();
	}

}
