package com.game.object;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import com.game.gfx.Texture;
import com.game.main.Game;
import com.game.object.util.Handler;
import com.game.object.util.ObjectId;

public class Enemy extends GameObject {
    private Texture tex = Game.getTexture();
    private BufferedImage[] sprite;
    private boolean hit;
    private float velX = 2;  // Velocidad de movimiento horizontal
    private float startX;    // Posición inicial
    private float moveRange = 100;  // Rango de movimiento en píxeles
    private Handler handler;
    private final float gravity = 0.1f; // Fuerza de gravedad (puedes ajustarlo para que caiga más rápido)
    private final float maxFallSpeed = 5.0f; // Velocidad máxima de caída

    
    // Control de dirección de movimiento
    private long lastDirectionChangeTime = 0;
    private long directionChangeDelay = 300; // Tiempo mínimo en milisegundos entre cambios de dirección
    
    public Enemy(int x, int y, int width, int height, int escala, Handler handler) {
        super(x, y, ObjectId.Enemigo, width, height, escala);
        sprite = tex.getEnemy();
        startX = x; 
        this.handler = handler;
    }

    @Override
    public void tick() {
    	if (!hit) {
            long currentTime = System.currentTimeMillis();

            // Cambiar dirección cada 2 segundos
            if (currentTime - lastDirectionChangeTime >= 2000) {
                velX = -velX; // Cambia de dirección
                lastDirectionChangeTime = currentTime; // Actualiza el tiempo de cambio de dirección
            }

            // Mueve el enemigo en la dirección actual
            setX(getX() + velX);
            setY(getVelY() + getY());    
            collision();
        }
    }
    
    private void collision() {
        for (int i = 0; i < handler.getGameObjs().size(); i++) {
            GameObject temp = handler.getGameObjs().get(i);

            if (temp.getId() == ObjectId.Bloque || temp.getId() == ObjectId.Tubo) {
                long currentTime = System.currentTimeMillis();

                // Colisión por el lado derecho
                if (getBoundsRight().intersects(temp.getBounds()) && currentTime - lastDirectionChangeTime > directionChangeDelay) {
                    setX(temp.getX() - getWidth()); // Alinear el enemigo a la izquierda del bloque
                    velX = -velX; // Cambiar dirección
                    lastDirectionChangeTime = currentTime; // Registrar el tiempo de cambio de dirección
                }

                // Colisión por el lado izquierdo
                if (getBoundsLeft().intersects(temp.getBounds()) && currentTime - lastDirectionChangeTime > directionChangeDelay) {
                    setX(temp.getX() + temp.getWidth()); // Alinear el enemigo a la derecha del bloque             
                    velX = -velX; // Cambiar dirección   
                    lastDirectionChangeTime = currentTime; // Registrar el tiempo de cambio de dirección
                }
                
                //por abajo
                if (getBoundsBottom().intersects(temp.getBounds())) { 
                	setVelY(0);
                	setY(temp.getY() - getHeight());
                	System.out.println("sihola");
                } 
            }
        }
    }
    
    @Override
    public void render(Graphics g) {
        if (!hit) {
            g.drawImage(sprite[0], (int) getX(), (int) getY(), (int) getWidth(), (int) getHeight(), null);
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle((int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());
    }
    
    public Rectangle getBoundsRight() {
        return new Rectangle((int) (getX() + getWidth() - 3), (int) getY(), 3, (int) getHeight());
    }

    public Rectangle getBoundsLeft() {
        return new Rectangle((int) getX(), (int) getY(), 3, (int) getHeight());
    }
    
    public Rectangle getBoundsBottom() {
        return new Rectangle((int) getX(), (int) (getY() + getHeight() - 5), (int) getWidth(), 5);
    }
    
    public boolean hit() {
        hit = true;
        return hit;
    }
}
