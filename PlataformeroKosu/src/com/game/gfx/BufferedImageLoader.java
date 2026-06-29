package com.game.gfx;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

public class BufferedImageLoader {
	private BufferedImage image;
	
	public BufferedImage loadImage(String path) throws IOException{
		try {
			image = ImageIO.read(getClass().getResource(path));
		} catch(IOException e) {
			e.printStackTrace();
		}
		return image;
	}
}
