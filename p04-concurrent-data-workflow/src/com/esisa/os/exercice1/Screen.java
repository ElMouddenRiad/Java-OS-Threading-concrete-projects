package com.esisa.os.exercice1;

import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import java.util.Vector;

import javax.swing.JPanel;

public class Screen extends JPanel{
	private static final long serialVersionUID = 1L;
	
	private List<Disque> list;
	private int width, height;
	
	public Screen(int width,int height) {
		setBackground(Color.black);
		setLayout(null);
		addMouseListener(new Screenlistener(this));
		this.width=width;
		this.height=height;
		
		list = new Vector<Disque>();

	}
	
	public Disque newDisque(int x, int y) {
		Disque p = new Disque(x,y,this);
		add(p);
		list.add(p);
		p.start();
		return p;
	}
	
	@Override
	public Dimension getPreferredSize() {
		return new Dimension(width,height);
	}

}

