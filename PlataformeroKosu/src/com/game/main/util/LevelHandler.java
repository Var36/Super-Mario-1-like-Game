package com.game.main.util;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

import com.game.gfx.BufferedImageLoader;
import com.game.object.Block;
import com.game.object.DeathZone;
import com.game.object.Enemy;
import com.game.object.GreenPowerUp;
import com.game.object.Yellow;
import com.game.object.Blue;
import com.game.object.Meta;
import com.game.object.Player;
import com.game.object.RedPowerUp;
import com.game.object.Tubo;
import com.game.object.util.Handler;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

public class LevelHandler {
	
	private final String PARENT_FOLDER = "/level";
	
	private BufferedImageLoader loader;
	private BufferedImage levelTiles;
	private Handler handler;
	
	private Random random = new Random();
	
	public LevelHandler(Handler handler) {
		this.handler = handler;
		loader = new BufferedImageLoader();	
	}
	
	public void start() {
		setLevel(PARENT_FOLDER + "/level1-map.png");
		loadCharacters(PARENT_FOLDER + "/level1-enemies.png");
		spawnPowerUps();
	}
	
	public void setLevel(String levelTilesPath) {
		int width;
		int height;
		try {
			this.levelTiles = loader.loadImage(levelTilesPath);
			width = levelTiles.getWidth();
			height = levelTiles.getHeight();
			
			for (int i = 0; i < height; i++) {
				for (int j = 0; j < width; j++) {
					//getRGB returnea un int de 4 bytes, 32 bits 0000 0000 (alfa), 0000 0000 (r), 0000 0000 (g), 0000 0000 (b)
					int pixel = levelTiles.getRGB(j, i); //x, y
					int red = (pixel >> 16) & 0xff;
					int green = (pixel >> 8) & 0xff; //mueve los últimos 8 al principio
					int blue = pixel & 0xff;
					
					if (red == 255 && green == 255 && blue == 255) continue; //blanco
					
					if (red == green && red == blue) { // piso 100 100 100
						handler.addObj(new Block(j*16, i*16, 16, 16, 0, 3));
					} else if (blue == 0 && green == 0 && red == 5) { // Tubo 5 0 0
						handler.addObj(new Tubo(j*16, i*16, 32, 16, 0, 3, false));
					} else if (blue == 0 && green == 0 && red == 10) { // Tubo de costado
					    handler.addObj(new Tubo(j*16, i*16, 32, 16, 1, 3, false));
					} else if (blue == 0 && green == 0 && red == 15) { // Tercer Tubo
					    handler.addObj(new Tubo(j*16, i*16, 32, 16, 2, 3, false));
					} else if (blue == 0 && green == 0 && red == 20) { //tubo de costado
					    handler.addObj(new Tubo(j*16, i*16, 32, 16, 3, 3, false)); //cuarto tubo (de costado)
					} else if (blue == 0 && green == 0 && red == 25) {
					    handler.addObj(new Tubo(j*16, i*16, 32, 16, 0, 3, true)); //tubo normal ingresable
					} else if (blue == 0 && green == 0 && red == 30) { //tubo ingresable hacia arriba
					    handler.addObj(new Tubo(j*16, i*16, 32, 16, 2, 3, true));
					} else if (blue == 0 && green == 255 && red == 0) { // Meta (verde puro 0 )
						handler.addObj(new Meta(j*16, i*16, 3)); 
					} else if (blue == 60 && green == 10 && red == 60) { // DeathZone (60 10 60)
						handler.addObj(new DeathZone(j*16, i*16, 3)); 
					}
				}
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	private void loadCharacters(String levelCharactersPath) {
		int width;
		int height;
		try {
			this.levelTiles = loader.loadImage(levelCharactersPath);
			width = levelTiles.getWidth();
			height = levelTiles.getHeight();
			
			for (int i = 0; i< height; i++) {
				for (int j = 0; j< width; j++) {
					int pixel = levelTiles.getRGB(j, i);
					int red = (pixel >> 16) & 0xff;
					int green = (pixel >> 8) & 0xff; 
					int blue = pixel & 0xff;
					
					if (red == 255 && green == 255 && blue == 255) continue; 
					System.out.println("\n-----\nrojo: " + red + "\n azul" + blue + "\n verde: " + green + "\n------\n");
					if (red == 123 && blue == 0 && green == 0) {
						handler.setPlayer(new Player(j*16, i*16, 3, handler));
					}
					if (red == 0 && blue == 0 && green == 0) {
						handler.addObj(new Enemy(j*16, i*16, 16, 16, 3, handler));
					}
						
				}
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}	

	private void spawnPowerUps() {
		final int MIN_X = 50;
		final int MAX_X = 500;
		final int MIN_Y = 400;
		final int MAX_Y = 600;

		int randomX = random.nextInt(MAX_X - MIN_X + 1) + MIN_X; // X entre MIN_X y MAX_X
		int randomY = random.nextInt(MAX_Y - MIN_Y + 1) + MIN_Y; // Y entre MIN_Y y MAX_Y

		RedPowerUp redPowerUp = new RedPowerUp(randomX, randomY, 1);
		handler.addObj(redPowerUp);
		
		RedPowerUp redPowerUp2 = new RedPowerUp(randomX+2000, randomY, 1);
		handler.addObj(redPowerUp);
		
		GreenPowerUp greenPowerUp = new GreenPowerUp(randomX + 1600, randomY, 1);
		handler.addObj(greenPowerUp);
		
		Yellow yellowPowerUp = new Yellow(randomX + 800, randomY, 1);
		handler.addObj(yellowPowerUp);
		
		Blue bluePowerUp = new Blue(randomX + 450, randomY, 1);
		handler.addObj(bluePowerUp);
		
	}
}