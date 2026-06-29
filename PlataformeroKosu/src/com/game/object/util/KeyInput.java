package com.game.object.util;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

//Extendiendo KeyAdapter permite a la clase a convertirse en KeyEvent Listener
//Un KeyEvent Listener acciona cuando ciertos eventos ocurren (keyPress, keyRelease)

public class KeyInput extends KeyAdapter {
	
	private boolean[] keyDown = new boolean[4];
	private Handler handler;
	
	public KeyInput(Handler handler) {
		this.handler = handler;
	}
	
	@Override
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		
		if(key == KeyEvent.VK_ESCAPE) {
			System.exit(0);
		}
		
		//Saltar
		if(key == KeyEvent.VK_W) {
			if (!handler.getPlayer().isNoJumps()) {
				if (!handler.getPlayer().hasJumped()) { //Este if previene que el jugador salte si ya está saltando (doble, triple, infinito salto)
					handler.getPlayer().setVelY(-15); //negativo hace q vaya arriba (el eje Y está invertido)
					keyDown[0] = true;
					handler.getPlayer().setJumped(true);
				}
			}
		}
		
		//Izquierda
		if (key == KeyEvent.VK_A) {
			if (!handler.getPlayer().isGreen() && !handler.getPlayer().isBadGreen()) {
				handler.getPlayer().setVelX(-8); //Valor negativo hace q vaya para la izquierda
				keyDown[1] = true;
			} else if (handler.getPlayer().isGreen()){
				handler.getPlayer().setVelX(-16); 
				keyDown[1] = true;
			} else if (handler.getPlayer().isBadGreen()) {
				handler.getPlayer().setVelX(-4); 
				keyDown[1] = true;
			}
		}
		
		//Derecha
		if (key == KeyEvent.VK_D) {
			handler.getPlayer().setVelX(8); 
			keyDown[2] = true;
			if (!handler.getPlayer().isGreen() && !handler.getPlayer().isBadGreen()) {
				handler.getPlayer().setVelX(8); 
				keyDown[2] = true;
			} else if (handler.getPlayer().isGreen()){
				handler.getPlayer().setVelX(16); 
				keyDown[2] = true;
			} else if (handler.getPlayer().isBadGreen()) {
				handler.getPlayer().setVelX(4); 
				keyDown[2] = true;
			}
		}
		
	}
	
	@Override
	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		
		if (key == KeyEvent.VK_W) {
			keyDown[0] = false;
		}
		
		if (key == KeyEvent.VK_A) {
			keyDown[1] = false;
		}
		
		if (key == KeyEvent.VK_D) {
			keyDown[2] = false;
		}
		
		if (!keyDown[1] && !keyDown[2]) {
			handler.getPlayer().setVelX(0);
		}
	}
	
}
