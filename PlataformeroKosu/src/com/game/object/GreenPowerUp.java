package com.game.object;

import java.awt.Color;
import java.util.Random;

import com.game.main.Game;

public class GreenPowerUp extends PowerUp {
    private final Random random = new Random();
    private final int probabilidadEfectoPositivo;

    public GreenPowerUp(float x, float y, int escala) {
        super(x, y, Color.GREEN, escala);
        this.probabilidadEfectoPositivo = 50;
    }

    @Override
    protected void applyEffect(Player player) {
        System.out.println("Efecto de power up verde activado");

        boolean efectoPositivo = random.nextInt(100) < probabilidadEfectoPositivo;

        if (efectoPositivo) {
        	player.setGreen(true);
            new Thread(() -> {
                try {
                    Thread.sleep(10000); // Espera 10 segundos (10,000 milisegundos)
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                player.setGreen(false);
            }).start();
        } else {
        	player.setBadGreen(true);
            new Thread(() -> {
                try {
                    Thread.sleep(10000); // Espera 10 segundos (10,000 milisegundos)
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                player.setBadGreen(false);
            }).start();
        }
    }

    @Override
    protected void revertEffect(Player player) {
        // Puedes implementar el efecto de reversión aquí si es necesario
    }
}