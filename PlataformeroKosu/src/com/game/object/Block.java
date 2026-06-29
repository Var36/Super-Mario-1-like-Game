package com.game.object;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import com.game.gfx.Texture;
import com.game.main.Game;
import com.game.object.util.ObjectId;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

public class Block extends GameObject{

	private Texture tex = Game.getTexture();
	private int index;
	private BufferedImage[] sprite;
	private boolean hit;
	private Debris debris;
	
	public Block(int x, int y, int width, int height, int index, int escala) {
		super(x, y, ObjectId.Bloque, width, height, escala);
		this.index = index;
		sprite = tex.getTile1();
	}

	@Override
	public void tick() {
		if (hit) {
			debris.tick();
		}
	}
	
	public boolean shouldRemove() {
		if (debris.shouldRemove()) {
			return true;
		}
		return false;
	}

	@Override
	public void render(Graphics g) {
		//código temporal
		/*g.setColor(Color.white);
		g.drawRect((int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());*/
		if (!hit) {
			g.drawImage(sprite[index], (int) getX(), (int) getY(), (int) getWidth(), (int) getHeight(), null);
		} else {
			debris.draw(g);
		}
		
	}

	@Override
	public Rectangle getBounds() { //Importate: Utilizado para detectar colisiones
		return new Rectangle((int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());
	}
	
	public boolean hit() {
		hit = true;
		debris = new Debris(getX(), getY(), getWidth(), getHeight(), getScale());
		return hit;
	}
	
}
