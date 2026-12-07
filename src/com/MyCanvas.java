package com;
import java.awt.*;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class MyCanvas extends Canvas {
	public void paint(Graphics g)
	{
		Toolkit t =  Toolkit.getDefaultToolkit();
		Image i = new ImageIcon(getClass().getResource("/image 3.jpg")).getImage();
        g.drawImage(i,120,100,this);
       
		
	}
	public static void main(String args[])
	{
		MyCanvas m = new MyCanvas();
		JFrame f = new JFrame();
		f.add(m);
		f.setSize(400,400);
		f.setVisible(true);
		
	}

}
