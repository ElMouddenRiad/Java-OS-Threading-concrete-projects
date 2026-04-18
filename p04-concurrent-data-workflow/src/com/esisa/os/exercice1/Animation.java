package com.esisa.os.exercice1;
import javax.swing.*;
import java.awt.*;

public class Animation extends JFrame {
	private static final long serialVersionUID = 1L;
		private Screen screen;

        public Animation() {
            JPanel root = new JPanel();
            root.setLayout(new BorderLayout());
            JButton quitButton = new JButton("Quitter");
            quitButton.addActionListener(e -> System.exit(0));
            root.add("South", quitButton);

            screen = new Screen(1000,500);
    		root.add("Center",screen);

            setContentPane(root);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(800, 600);
            setLocationRelativeTo(null);
            setVisible(true);
        }

        public static void main(String[] args) {
        	new Animation();
        }
    
}
