package com.game.object;

import java.awt.Color;
import java.util.Random;

import com.game.main.Game;

public class Blue extends PowerUp {
	private final Random random = new Random();
    private final int probabilidadEfectoPositivo;

    public Blue(float x, float y, int escala) {
        super(x, y, Color.BLUE, escala);
        this.probabilidadEfectoPositivo = 50;
    }

    @Override
    protected void applyEffect(Player player) {
        System.out.println("Efecto de power up verde activado");

        boolean efectoPositivo = random.nextInt(100) < probabilidadEfectoPositivo;

        if (efectoPositivo) {
        	player.setInvencible(true);
            new Thread(() -> {
                try {
                    Thread.sleep(10000); // Espera 10 segundos (10,000 milisegundos)
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                player.setInvencible(false);
            }).start();
        } else {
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
        }
    }

    @Override
    protected void revertEffect(Player player) {
        // Puedes implementar el efecto de reversión aquí si es necesario
    }
}
