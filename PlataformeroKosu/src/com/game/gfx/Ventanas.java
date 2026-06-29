package com.game.gfx;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

import java.awt.Dimension;
import javax.swing.JFrame;
import com.game.main.Game;

public class Ventanas {
	private JFrame frame;
	private Dimension size;
	
	public Ventanas(int width, int height, String title, Game juego) {
		size = new Dimension(width, height);
		frame = new JFrame(title);
		
		frame.setPreferredSize(size);
		frame.setMaximumSize(size);
		frame.setMinimumSize(size);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setLocationRelativeTo(null);
		frame.add(juego);
		frame.setVisible(true);
		
	}
	
	public JFrame getFrame() {
		return this.frame;
	}
}
