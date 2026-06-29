package com.game.object;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import com.game.gfx.Texture;
import com.game.main.Game;
import com.game.object.util.ObjectId;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

public class Tubo extends GameObject{
	private Texture tex = Game.getTexture();
	private int index;
	private BufferedImage[] sprite;
	
	private boolean ingresable;
	
	public Tubo(int x, int y, int width, int height, int index, int escala, boolean ingresable) {
		super(x, y, ObjectId.Tubo, width, height, escala);
		this.ingresable = ingresable;
		this.index = index;
		sprite = tex.getPipe1();
	}

	@Override
	public void tick() {
		
	}

	@Override
	public void render(Graphics g) {
		g.drawImage(sprite[index], (int) getX(), (int) getY(), (int) getWidth(), (int) getHeight(), null);
	}

	@Override
	public Rectangle getBounds() { //Importate: Utilizado para detectar colisiones
		return new Rectangle((int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());
	}
	
}
