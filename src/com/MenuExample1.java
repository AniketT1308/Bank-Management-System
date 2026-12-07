package com;
import javax.swing.*;
import java.awt.event.*;
public class MenuExample1 implements ActionListener {
	JFrame   f1;
	JMenuBar mb;
	JMenu file,edit,help;
	JMenuItem cut,copy,paste,selectall;
	JTextArea t1;
	MenuExample1()
	{
		
		f1 = new JFrame();
		cut = new JMenuItem("Cut");
		copy = new JMenuItem("Copy");
		paste = new JMenuItem("Paste");
		selectall = new JMenuItem("SelectAll");
		cut.addActionListener(this);
		copy.addActionListener(this);
		paste.addActionListener(this);
		selectall.addActionListener(this);
		mb = new JMenuBar();
		file = new JMenu("File");
		edit = new JMenu("Edit");
		help = new JMenu("Help");
		edit.add(cut);
		edit.add(copy);
		edit.add(paste);
		edit.add(selectall);
		mb.add(file);
		mb.add(edit);
		mb.add(help);
		t1 = new JTextArea();
		t1.setBounds(5,5,360,320);
		f1.add(mb);
		f1.add(t1);
		f1.setJMenuBar(mb);
		f1.setSize(400,400);
		f1.setLayout(null);
		
		f1.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==cut)
			t1.cut();
		if(e.getSource()==copy)
			t1.copy();
		if(e.getSource()==paste)
			t1.paste();
		if(e.getSource()==selectall)
			t1.selectAll();
		
	}
	public static void main (String args[])
	{
		new MenuExample1();
	}

}
