package com;
import javax.swing.*;
import java.awt.event.*;

public class PopupMenuExample {
	PopupMenuExample()
	{
		final JFrame f1 = new JFrame("popup menu example");
		final JLabel label = new JLabel();
		label.setHorizontalAlignment(JLabel.CENTER);
		label.setSize(400,400);
		final JPopupMenu popupmenu = new JPopupMenu("EDIT");
		JMenuItem cut = new JMenuItem ("cut");
		JMenuItem copy = new JMenuItem ("copy");
		JMenuItem paste = new JMenuItem ("paste");
	    popupmenu.add(cut);
	    popupmenu.add(copy);

	    popupmenu.add(paste);
	    f1.addMouseListener(new MouseAdapter() {
		
			
		
			
			@Override
			public void mouseClicked(MouseEvent e) {
				
				// TODO Auto-generated method stub
				popupmenu.show(f1,e.getX(),e.getY());
				
			}
		});
	    cut.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				label.setText("cut MenuItem Clicked.");
				
			}
		});
	    
        copy.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				label.setText("copy MenuItem Clicked.");
				
			}
		});
        
       paste.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				label.setText("paste MenuItem Clicked.");
				
			}
		});
       f1.add(label);
       f1.add(popupmenu);
       f1.setSize(400,400);
       f1.setLayout(null);
       f1.setVisible(true);

	    
	}
	public static void main(String args[])
	{
		new PopupMenuExample();
	}

}
