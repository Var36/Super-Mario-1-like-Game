package com.game.object;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

import java.awt.Graphics;
import java.awt.Rectangle;
import com.game.object.util.ObjectId;

public abstract class GameObject {
	private float x;
	private float y;
	private ObjectId id;
	private float velX, velY;
	private float width, height;
	private int escala;
	
	public GameObject(float x, float y, ObjectId id, float width, float height, int escala) {
		this.x = x * escala;
		this.y = y * escala;
		this.id = id;
		this.width = width * escala;
		this.height = height * escala;
		this.escala = escala; 	
	}
	
	public abstract void tick();
	public abstract void render(Graphics g);
	public abstract Rectangle getBounds();
	
	public void aplicarGravedad() {
		velY += 0.5f; // positivo pq el eje y está invertido
	}

	//------Getters y Setters
	public float getX() {
		return x;
	}

	public void setX(float x) {
		this.x = x;
	}

	public float getY() {
		return y;
	}

	public void setY(float y) {
		this.y = y;
	}

	public ObjectId getId() {
		return id;
	}

	public void setId(ObjectId id) {
		this.id = id;
	}

	public float getVelX() {
		return velX;
	}

	public void setVelX(float velX) {
		this.velX = velX;
	}

	public float getVelY() {
		return velY;
	}

	public void setVelY(float velY) {
		this.velY = velY;
	}

	public float getWidth() {
		return width;
	}

	public void setWidth(float width) {
		this.width = width * escala;
	}

	public float getHeight() {
		return height;
	}

	public void setHeight(float height) {
		this.height = height * escala;
	}
	
	public int getScale() {
		return escala;
	}
	
	public void setScala(int escala) {
		this.escala = escala;
	}
}