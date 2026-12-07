package com;
import javax.swing.*;
import java.awt.*;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
public class ScrollBar {
	ScrollBar()
	{
		JFrame f = new JFrame("ScrollBar Example");
		final JLabel  label = new JLabel();
		label.setHorizontalAlignment(JLabel.CENTER);
		label.setSize(40,100);
		final JScrollBar s= new JScrollBar();
		s.setBounds(100, 100, 50, 100);
		f.add(s);
		f.add(label);
		f.setSize(400,400);
		f.setLayout(null);
		f.setVisible(true);
		s.addAdjustmentListener(new AdjustmentListener() {
			
			@Override
			public void adjustmentValueChanged(AdjustmentEvent e) {
				label.setText("Vertical ScrollBar value is:"+s.getValue());
				// TODO Auto-generated method stub
				
			}
		});
		
	}
	public static void main(String args[])
	{
		new ScrollBar();
	}

}
