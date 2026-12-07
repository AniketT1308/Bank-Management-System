package com;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.text.*;

public class DigitalWatchExample implements Runnable{
	JFrame f1;
	Thread t = null;
	int hours=0,minutes = 0,seconds =0;
	String timeString ="";
	JButton b1;
	DigitalWatchExample()
	{
		f1 = new JFrame ();
		t = new Thread(this);
		t.start();
		b1 = new JButton();
		b1.setBounds(100, 100, 100, 50);
		f1.add(b1);
		f1.setSize(400,400);
		f1.setLayout(null);
	    f1.setVisible(true);
	    
		
	}
	

	@Override
	public void run() {
		try {
			while(true) {
				
				Calendar cal = Calendar.getInstance();
				hours= cal.get(Calendar.HOUR_OF_DAY);
				if(hours>12)hours-=12;
				minutes = cal.get(Calendar.MINUTE);
				seconds = cal.get(Calendar.SECOND);
				
				
				SimpleDateFormat formatter = new SimpleDateFormat("hh:mm:ss");
				Date date = cal.getTime();
				timeString = formatter.format(date);
				
				
				printTime();
				t.sleep(1000);
				
			}
		}
		catch(Exception e) {}
		
		// TODO Auto-generated method stub
		
	}
	public void printTime()
	{
		b1.setText(timeString);
		
	}
	public static void main(String args[])
	{
		new DigitalWatchExample();
	}

}
