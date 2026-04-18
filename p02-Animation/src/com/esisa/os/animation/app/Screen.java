package com.esisa.os.animation.app;

import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import java.util.Vector;

import javax.swing.JPanel;

public class Screen extends JPanel{
	private static final long serialVersionUID = 1L;
	
	private List<Pingouin> list;
	private int width, height;
	
	public Screen(int width,int height) {
		setBackground(Color.black);
		setLayout(null);
		addMouseListener(new Screenlistener(this));
		this.width=width;
		this.height=height;
		
		list = new Vector<Pingouin>();

	}
	
	public Pingouin newPingouin(int x, int y) {
		Pingouin p = new Pingouin("p" + list.size(),x,y,this);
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
