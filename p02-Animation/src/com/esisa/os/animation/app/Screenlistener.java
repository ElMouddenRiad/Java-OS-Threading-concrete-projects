package com.esisa.os.animation.app;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JPanel;

public class Screenlistener implements MouseListener {
	// pour creer un pingouin on a besoin de screen
	private Screen screen;
	
	public Screenlistener(Screen screen) {
		this.screen = screen;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		screen.newPingouin(e.getX() , e.getY());
		//System.out.println(e.getX() + e.getY());
	}

	@Override
	public void mousePressed(MouseEvent e) {}

	@Override
	public void mouseReleased(MouseEvent e) {}

	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {}

}
