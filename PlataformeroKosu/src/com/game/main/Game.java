package com.game.main;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;

import com.game.gfx.Camera;
import com.game.gfx.Texture;
import com.game.gfx.Ventanas;
import com.game.gfx.EndPanel;
import com.game.main.util.LevelHandler;
import com.game.object.util.Handler;
import com.game.object.util.KeyInput;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Game extends Canvas implements Runnable {
	private static Game instance;
	
	//Constantes
	private static final String NOMBRE = "The Ring of the Soul of Super Happy Clippy Boy (ADVENTURES!!!)";
	private static final int MILIS_POR_SEGUNDO =1000;
	private static final int NANOS_POR_SEGUNDO = 1000000000;
	private static final double NUM_TICKS = 60.0;
	private static final int VENTANA_WIDTH = 960;
	private static final int VENTANA_HEIGHT = 720;	
	private static final int SCREEN_WIDTH = VENTANA_WIDTH - 67;
	private static final int SCREEN_HEIGHT = VENTANA_HEIGHT;
	private static final int SCREEN_OFFSET = 16*3;
	
	//Variables
	private boolean andando;
	
	//Componentes
	private Thread hilo;
	private Handler handler;
	private Camera cam;
	private static Texture tex;
	private LevelHandler levelHandler;
	private JFrame frame;
	private EndPanel endPanel;
	
	public Game() {
		instance = this;
		iniciar();
	}
	
	public static void main(String[] args) {
		new Game();
	}
	
	private void iniciar() {
		tex = new Texture();
		
		handler = new Handler();
		this.addKeyListener(new KeyInput(handler)); // Cada vez que una tecla esté siendo presionada, el listener va a estar atento a eso
		
		levelHandler = new LevelHandler(handler);
		levelHandler.start();
		
		//código temporal
		/*handler.setPlayer(new Player(32, 32, 2, handler));
		for(int i = 0; i < 20; i++) { //20 va a ser la cantidad de bloques
			handler.addObj(new Block(i*32, 32*10, 32, 32, 10, 1)); //la primera es x, lo q va a permitir q se expanda a la izquierda, y como y es positivo va a estar bien abajo
		}
		for (int i = 0; i < 30; i++) {
			handler.addObj(new Block(i*32, 32*15, 32, 32, 1, 1)); //anteúltimo valor para la textura del bloque
		}
		handler.addObj(new Block(32*4, 32*14, 32, 32, 6, 1)); //Multiplicar al 32 es el equivalente a ponerlo 1 bloque más arriba
		handler.addObj(new Tubo(32*8, 32*14, 32, 32, 1, 1, false));*/
		//---
		
		cam = new Camera(0, SCREEN_OFFSET);
		Ventanas ventana = new Ventanas(VENTANA_WIDTH, VENTANA_HEIGHT, NOMBRE, this);
		frame = ventana.getFrame();
		
		start();
	}
	
	private synchronized void start() {
		hilo = new Thread(this);
		hilo.start();
		andando = true;
	}
	
	private synchronized void stop() {
		try {
			if(hilo != null && andando) {
				andando = false;
				hilo.join();
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		long ultimaVez = System.nanoTime();
		double cantidadDeTicks = NUM_TICKS;
		double ns = NANOS_POR_SEGUNDO / cantidadDeTicks;
		double delta = 0;
		long timer = System.currentTimeMillis();
		int frames = 0;
		int updates = 0;
		
		while (andando) {
			long ahora = System.nanoTime();
			delta += (ahora - ultimaVez) / ns;
			ultimaVez = ahora;
			
			while (delta >= 1) {
				tick();
				updates++;
				delta--;
			}
			
			if (andando) {
				render();
				frames++;
			}
			
			if (System.currentTimeMillis() - timer > MILIS_POR_SEGUNDO) {
				timer += MILIS_POR_SEGUNDO;
				System.out.println("FPS: "+ frames + " TPS: " + updates);
				updates = 0;
				frames = 0;
			}
		}
		stop();
	}
	
	private void tick() {
		handler.tick();
		cam.tick(handler.getPlayer());
	}
	
	private void render() {
		BufferStrategy buf = this.getBufferStrategy();
		if (buf == null) {
			this.createBufferStrategy(3);
			return; 
		}
		//pone los gráficos :D
		Graphics g = buf.getDrawGraphics();
		Graphics2D g2d = (Graphics2D) g; //Graficos 2d extiende de graficos y tiene funcionalidades extra
		
		g.setColor(new Color(91, 142, 215));
		g.fillRect(0, 0, VENTANA_WIDTH, VENTANA_HEIGHT);
		
		g2d.translate(cam.getX(), cam.getY()); //antes del renderizar todos los game objects hará una traducción del gráficos, traduce los valores x e y de la cam, esta línea es la q hace mover la cam
		handler.render(g); 
		g2d.translate(-cam.getX(), -cam.getY()); //no es realmente necesario pero está para prevenir bugs
		
		//limpiando para el siguiente frame B)
		g.dispose();
		buf.show();
	}
	
	public void showEndPanel(boolean isVictory) {
		if (endPanel == null) {
			endPanel = new EndPanel(this, isVictory);
		} else {
			endPanel.updatePanel(isVictory);
		}
		
		SwingUtilities.invokeLater(() -> {
			frame.getContentPane().removeAll();
			frame.getContentPane().add(endPanel);
            frame.revalidate();
            frame.repaint();
            frame.setFocusable(true);
            frame.requestFocusInWindow();
		});
		
		stop();
	}
	
	public void restart() {
		SwingUtilities.invokeLater(() -> {
			frame.dispose();
			Game nuevaInstancia = new Game();
			System.out.println("SE GENERO la nueva instancia");
		});
	}
	
	//Getters & Setters
	public static Game getGameInstance() {
		return instance;
	}
	
	public static int getVentanaWidth() {
		return VENTANA_WIDTH;
	}

	public static int getVentanaHeight() {
		return VENTANA_HEIGHT;
	}

	public static int getScreenWidth() {
		return SCREEN_WIDTH;
	}

	public static int getScreenHeight() {
		return SCREEN_HEIGHT;
	}

	public static Texture getTexture() {
		return tex;
	}
}