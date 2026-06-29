package com.game.object;

import com.game.object.util.ObjectId;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class DeathZone extends GameObject {
	
	public DeathZone(float x, float y, int escala) {
		super(x, y, ObjectId.DeathZone, 16, 32, escala);
	}
	
	@Override
	public void tick() {
	}
	
	@Override
	public void render(Graphics g) {
		g.setColor(Color.RED);
		g.fillRect((int)getX(), (int)getY(), (int)getWidth(), (int)getHeight());
	}
	
	@Override
	public Rectangle getBounds() {
		return new Rectangle((int)getX(), (int)getY(), (int)getWidth(), (int)getHeight());
	}
	
}
