package com;
import javax.swing.*;
import javax.swing.event.*;
public class SpinnerExample {
	public static void main (String args[])
	{
		JFrame f1 = new JFrame("Sppiner Example");
		final JLabel label = new JLabel();
		label.setHorizontalAlignment(JLabel.CENTER);
		label.setSize(250,100);
		SpinnerModel value = new SpinnerNumberModel(5,0,10,1);
		JSpinner spinner = new JSpinner (value);
		spinner.setBounds(100,100,50,30);
		f1.add(spinner);
		f1.add(label);
		f1.setSize(300,300);
		f1.setLayout(null);
		f1.setVisible(true);
		spinner.addChangeListener(new ChangeListener() {
			
			@Override
			public void stateChanged(ChangeEvent e) {
				label.setText("Value:"+((JSpinner)e.getSource()).getValue());
				// TODO Auto-generated method stub
				
			}
		});
	}

}
