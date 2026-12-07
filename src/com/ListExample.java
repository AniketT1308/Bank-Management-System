package com;
import javax.swing.*;
import java.awt.event.*;

public class ListExample {
	ListExample()
	{
		JFrame f1 = new JFrame();
		final JLabel label = new JLabel();
		label.setSize(500,100);
		JButton b1 = new JButton("Show");
		b1.setBounds(200, 150, 80, 30);
		final DefaultListModel<String>l1 = new DefaultListModel<>();
		l1.addElement("C");
		l1.addElement("Java");
		l1.addElement("C++");
		l1.addElement("PHP");
		l1.addElement("React");
		final JList<String> list1  = new JList<>(l1);
		list1.setBounds(100,100,75,75);
		DefaultListModel<String>l2 = new DefaultListModel<>();
		l2.addElement("HTML");
		l2.addElement("Python");
		l2.addElement("JavaScript");
		l2.addElement(".net");
		l2.addElement("Anguler");
		final JList<String> list2  = new JList<>(l2);
		list2.setBounds(100,200,75,75);
		f1.add(list1);
		f1.add(list2);
		f1.add(b1);
		f1.add(label); 
		f1.setSize(500,500);
		f1.setLayout(null);
		f1.setVisible(true);
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				String data="";
				if(list1.getSelectedIndex()!=-1) {
					data+="Programming language Selected:"+list1.getSelectedValue();
					label.setText(data);
			}
				if(list2.getSelectedIndex()!=-1) {
					data +=",FrameWork Selected:";
					for(Object frame:list2.getSelectedValues())
					{
						data+=frame+"";
					}
				}
				label.setText(data);
				
		}
		
		
	});

}
	public static void main(String args[])
	{
		new ListExample();
	}
}
