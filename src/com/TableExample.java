package com;
import javax.swing.*;


public class TableExample {
	JFrame f1;
	TableExample()
	{
		f1 = new JFrame();
		String data [][]= {{"101","Aniket","245100"},{"102","manali","214500"},{"103","preetik","120050"}};
		String column[]= {"ID","NAME","SALARY"};
		JTable jt = new JTable(data,column);
		jt.setBounds(30, 40, 200, 300);
		JScrollPane sp = new JScrollPane(jt);
		f1.add(sp);
		f1.setSize(300,400);
		f1.setVisible(true);
	}
	public static void main(String args[])
	{
		new TableExample();
	}

}
