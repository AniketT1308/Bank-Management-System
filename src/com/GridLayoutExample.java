package com;
import java.awt.*;
import javax.swing.*;

public class GridLayoutExample {
	JFrame frameobj;
	GridLayoutExample ()
	{
		frameobj = new JFrame();
		JButton btn1 = new JButton("1");
		JButton btn2 = new JButton("2");
		JButton btn3 = new JButton("3");
		JButton btn4 = new JButton("4");
		JButton btn5 = new JButton("5");
		JButton btn6 = new JButton("6");
		JButton btn7 = new JButton("7");
		JButton btn8 = new JButton("8");
		JButton btn9 = new JButton("9");
		frameobj.add(btn1);
		frameobj.add(btn2);
		frameobj.add(btn3);
		frameobj.add(btn4);
		frameobj.add(btn5);
		frameobj.add(btn6);
		frameobj.add(btn7);
		frameobj.add(btn8);
		frameobj.add(btn9);
		frameobj.setLayout(new GridLayout());
		frameobj.setSize(500,500);
		frameobj.setVisible(true);
	}
	public static void main(String args[])
	{
		new GridLayoutExample();
	}

}
