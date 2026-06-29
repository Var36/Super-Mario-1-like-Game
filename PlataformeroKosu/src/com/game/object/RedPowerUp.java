package com.game.object;

import java.awt.Color;
import java.util.Random;

import com.game.main.Game;

public class RedPowerUp extends PowerUp {
	private final Random random = new Random();
	private final int probabilidadEfectoPositivo;

	private boolean effectApplied;

	public RedPowerUp(float x, float y, int escala) {
		super(x, y, Color.RED, escala);
		this.probabilidadEfectoPositivo = 50;
		this.effectApplied = false;
	}

	@Override
	protected void applyEffect(Player player) {
		if (!effectApplied) {
			System.out.println("Posición original: (" + player.getX() + ", " + player.getY() + ")");

			boolean efectoPositivo = random.nextInt(100) < probabilidadEfectoPositivo;

			float nuevaPosX = player.getX();

			if (efectoPositivo) {
				//nuevaPosX += 500;
				player.setLarge(true);
				System.out.println("Se aplicó un efecto positivo de power up rojo");
			} else {
				//nuevaPosX -= 400; // LEFT
				if (!player.isInvencible()) {
	        		if (player.isLarge()) {
	    				player.setLarge(false);
	    			} else {
	    				System.out.println("¡DERROTA!");
	    				Game game = Game.getGameInstance();
	    				if (game != null) {
	    					game.showEndPanel(false);
	    				}
	    			}
	        	}
				System.out.println("Se aplicó un efecto negativo en power up rojo");
			}


			System.out.println("Nueva posición: (" + player.getX() + ", " + player.getY() + ")");

			effectApplied = true;
		}
	}

	@Override
	protected void revertEffect(Player player) {
	}

}