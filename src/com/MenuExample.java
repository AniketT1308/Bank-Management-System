package com;
import javax.swing.*;

public class MenuExample {
	JMenu menu,submenu;
	JMenuItem i1,i2,i3,i4,i5;
	MenuExample()
	{
		JFrame f = new JFrame("Menu and MenuItem");
		JMenuBar mb = new JMenuBar();
		menu = new JMenu("menu");
		submenu = new JMenu("submenu");
		i1=new JMenuItem("item 1");
		i2=new JMenuItem("item 2");
		i3=new JMenuItem("item 3");
		i4=new JMenuItem("item 4");
		i5=new JMenuItem("item 5");
		menu.add(i1);
		menu.add(i2);
		menu.add(i3);
		menu.add(i4);
		menu.add(i5);
		menu.add(submenu);
		mb.add(menu);
		f.setJMenuBar(mb);
		f.setSize(400,400);
		f.setLayout(null);
		
		f.setVisible(true);
	}
	public static void main (String args[])
	{
		new MenuExample();
	}

}
