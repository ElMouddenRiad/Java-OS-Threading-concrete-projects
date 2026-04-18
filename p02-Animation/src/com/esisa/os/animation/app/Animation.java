package com.esisa.os.animation.app;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class Animation extends JFrame{
	private static final long serialVersionUID = 1L;
	
	private Screen screen;

	public Animation() {
		
		JPanel root = new JPanel();
		root.setLayout(new BorderLayout());
		JButton b1 = new JButton("Quitter"); 
		b1.addActionListener(new ExitAction());
		root.add("South",b1);
		
		;
		
		screen = new Screen(1000,500);
		root.add("Center",screen);
		
		/*screen.setBackground(Color.black);
		screen.setLayout(null);
		screen.addMouseListener(new Screenlistener(screen));
		*/


		
		/*Pingouin p1 = new Pingouin("P01", 500, 100);
		screen.add(p1);
		p1.start();
		*/
		
		//screen.add(new JTextField(20));
		//screen.add(new JButton("Valider"));
		//screen.add(new JButton("Annuler"));
		

		setContentPane(root);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000, 500);
		setLocationRelativeTo(null);
		setVisible(true);
		
	}

	public static void main(String[] args) {
		new Animation();

	}

}
