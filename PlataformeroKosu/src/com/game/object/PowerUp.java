package com.game.object;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import com.game.object.util.ObjectId;

public abstract class PowerUp extends GameObject{
	
	private Color color;
	private boolean isActive;
	private boolean hit;
	
	public PowerUp(float x, float y, Color color, int escala) {
		super(x, y, ObjectId.PowerUp, 16, 16, escala);
		this.color = color;
		this.isActive = true;
	}
	
	@Override
	public void tick() {
	}
	
	@Override
    public void render(Graphics g) {
        if (!hit) {
        	g.setColor(color);
            g.fillRect((int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());
    }
	
    public void collide(Player player) {
    	if(isActive) {
    		applyEffect(player);
    		isActive = false; // Desactiva tras la colisión
    	}
    }
    
    public boolean hit() {
		hit = true;
		return hit;
	}
    
    protected abstract void applyEffect(Player player);
    
    protected abstract void revertEffect(Player player);

}
