package com.game.object;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.LinkedList;

import com.game.gfx.Animation;
import com.game.gfx.Texture;
import com.game.main.Game;
import com.game.object.util.Handler;
import com.game.object.util.ObjectId;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

public class Player extends GameObject {
	private static final float WIDTH = 16;
	private static final float HEIGHT = 16;

	private Handler handler;
	private Texture tex;
	private PlayerState state; //Una clase puede contener objetos que son de una otra clase custom
	private Animation playerWalkL, playerWalkS;
	private BufferedImage[] currSprite;
	private Animation currAnimation;
	private BufferedImage[] spriteL, spriteS;
	private LinkedList<Block> removeBlocks; //una clase puede contener vectores y listas de otra clase custom
	private LinkedList<PowerUp> removePowerUp; //una lista es como un array, pero no tiene un límite de espacio
	private LinkedList<Enemy> removeEnemy;

	private boolean jumped = false;
	private boolean large = false;
	private boolean Green = false;
	private boolean badGreen = false;
	private boolean noJumps = false;
	private boolean invencible = false;
	
	public boolean isInvencible() {
		return invencible;
	}

	public void setInvencible(boolean invencible) {
		this.invencible = invencible;
	}

	public boolean isNoJumps() {
		return noJumps;
	}

	public void setNoJumps(boolean noJumps) {
		this.noJumps = noJumps;
	}

	public boolean isBadGreen() {
		return badGreen;
	}

	public void setBadGreen(boolean badGreen) {
		this.badGreen = badGreen;
	}

	public boolean isGreen() {
		return Green;
	}

	public void setGreen(boolean green) {
		Green = green;
	}

	public boolean isLarge() {
		return large;
	}

	public void setLarge(boolean large) {
		this.large = large;
	}
	private boolean forward = false;

	public Player(float x, float y, int escala, Handler handler) {
		super(x, y, ObjectId.Jugador, WIDTH, HEIGHT, escala);
		this.handler = handler;
		tex = Game.getTexture();

		removeBlocks = new LinkedList<Block>();
		removePowerUp = new LinkedList<PowerUp>();
		removeEnemy = new LinkedList<Enemy>();

		spriteL = tex.getMarioL();
		spriteS = tex.getMarioS();
		playerWalkL = new Animation(5, spriteL[1], spriteL[2], spriteL[3]); // velocidad 5, imagenes 3
		playerWalkS = new Animation(5, spriteS[1], spriteS[2], spriteS[3]);
		if (!large) {
			state = PlayerState.Small;
			currSprite = spriteS;
			currAnimation = playerWalkS;
		}	
		else{
			state = PlayerState.Large;
			currSprite = spriteL;
			currAnimation = playerWalkL;
		}	
	}

	@Override
	public void tick() {
		setX(getVelX() + getX());
		setY(getVelY() + getY());
		aplicarGravedad();
		colision();
		currAnimation.runAnimation();
	}

	@Override
	public void render(Graphics g) {
		// Código temporal
		/*
		 * g.setColor(Color.yellow); //rectángulito amarillo
		 * g.fillRect((int) getX(), (int) getY(), (int) WIDTH, (int) HEIGHT);
		 */
		// Código tempora
		
		if (large) {
	        // Cambiar a estado grande
	        state = PlayerState.Large;
	        currSprite = spriteL;
	        currAnimation = playerWalkL;
	        setWidth(32); // Cambiar el ancho
	        setHeight(32); // Cambiar la altura
	    } else if (!large) {
	        // Cambiar a estado pequeño
	        state = PlayerState.Small;
	        currSprite = spriteS;
	        currAnimation = playerWalkS;
	        setWidth(16); // Cambiar el ancho
	        setHeight(16); // Cambiar la altura
	    }
		 

		if (jumped) {
			if (forward) {
				g.drawImage(currSprite[5], (int) getX(), (int) getY(), (int) getWidth(), (int) getHeight(), null);
			} else {
				g.drawImage(currSprite[5], (int) (getX() + getWidth()), (int) getY(), (int) -getWidth(),
						(int) getHeight(), null);
			}
		} else if (getVelX() > 0) {
			currAnimation.drawAnimation(g, (int) getX(), (int) getY(), (int) getWidth(), (int) getHeight());
			forward = true;
		} else if (getVelX() < 0) {
			currAnimation.drawAnimation(g, (int) (getX() + getWidth()), (int) getY(), (int) -getWidth(),
					(int) getHeight());
			forward = false;
		} else {
			g.drawImage(currSprite[0], (int) getX(), (int) getY(), (int) getWidth(), (int) getHeight(), null);
		}

		// showBounds(g);
	}

	private void colision() {
		for (int i = 0; i < handler.getGameObjs().size(); i++) {
			GameObject temp = handler.getGameObjs().get(i);

			if (temp == this)
				continue;
			if (removeBlocks.contains(temp))
				continue;
			if (removePowerUp.contains(temp))
				continue;
			
			//Colision con enemigos
			if (temp.getId() == ObjectId.Enemigo && getBounds().intersects(temp.getBounds())) {

				setY(temp.getY() - temp.getHeight());
				setVelY(0);
				
				((Enemy) temp).hit();
				System.out.println("\n========= hit: " + ((Enemy) temp).hit() + "\n==================");
				removeEnemy.add((Enemy) temp);
			} else if (temp.getId() == ObjectId.Enemigo && (getBoundsTop().intersects(temp.getBounds()) ||
					getBoundsRight().intersects(temp.getBounds()) ||
					getBoundsLeft().intersects(temp.getBounds()))) {
				if (!invencible) {
					if (!large) {
						System.out.println("¡DERROTA!");
						Game game = Game.getGameInstance();
						if (game != null) {
							game.showEndPanel(false);
						}
					} else {
						large = false;
					}
				}
			}
			
			// Colision con PowerUps
			if (temp.getId() == ObjectId.PowerUp) {
				PowerUp powerUp = (PowerUp) temp;
				if (getBounds().intersects(temp.getBounds()) ||
						getBoundsTop().intersects(temp.getBounds()) ||
						getBoundsRight().intersects(temp.getBounds()) ||
						getBoundsLeft().intersects(temp.getBounds())) {
					
					setY(temp.getY() + temp.getHeight());
					setVelY(0);
					((PowerUp) temp).hit();
					System.out.println("\n========= hit: " + ((PowerUp) temp).hit() + "\n==================");
					removePowerUp.add((PowerUp) temp);
					
					powerUp.collide(this);
					//handler.removeObj(powerUp);
					
					if (powerUp instanceof RedPowerUp) {
						((RedPowerUp) powerUp).applyEffect(this);
					}
				}
			}

			// Colision con Meta
			if (temp.getId() == ObjectId.Meta) {
				if (getBounds().intersects(temp.getBounds()) ||
						getBoundsTop().intersects(temp.getBounds()) ||
						getBoundsRight().intersects(temp.getBounds()) ||
						getBoundsLeft().intersects(temp.getBounds())) {

					System.out.println("¡VICTORIA!");
					Game game = Game.getGameInstance();
					if (game != null) {
						game.showEndPanel(true);
					}
				}
			}

			// Colision con DeathZone
			if (temp.getId() == ObjectId.DeathZone) {
				if (getBounds().intersects(temp.getBounds()) ||
						getBoundsTop().intersects(temp.getBounds()) ||
						getBoundsRight().intersects(temp.getBounds()) ||
						getBoundsLeft().intersects(temp.getBounds())) {
					if (!invencible) {
						if (!large) {
							System.out.println("¡DERROTA!");
							Game game = Game.getGameInstance();
							if (game != null) {
								game.showEndPanel(false);
							}
						} else {
							large = false;
						}
					}
				}
			}

			if (temp.getId() == ObjectId.Bloque && getBoundsTop().intersects(temp.getBounds())) {

				setY(temp.getY() + temp.getHeight());
				setVelY(0);
				((Block) temp).hit();
				System.out.println("\n========= hit: " + ((Block) temp).hit() + "\n==================");
				removeBlocks.add((Block) temp);

			} else {
				if (getBounds().intersects(temp.getBounds())) { // Rectangle tiene intersects que chequea si dos
																// rectángulos se superponen, entonces estamos viendo si
																// el rectángulo de abajo del jugador está tocando el
																// bloque
					setY(temp.getY() - getHeight()); // Le restamos la altura del jugador, recordar que el eje Y está
														// invertido, con lo cual el jugador queda arriba del bloque
					setVelY(0);
					jumped = false; // Si estamos tocando el piso, no estamos saltando, esto nos permite volver a
									// saltar
				}

				if (getBoundsTop().intersects(temp.getBounds())) { // Rectángulo de arriba toca
					setY(temp.getY() + temp.getHeight()); // Como el eje Y está invertido, sumamos y quedamos abajo del
															// bloque sin poder pasar
					setVelY(0);
				}

				if (getBoundsRight().intersects(temp.getBounds())) { // Si nuestro rectángulo derecho toca el bloque
					setX(temp.getX() - getWidth()); // Como chocamos por derecha, nuestro jugador queda a la izquierda
													// del bloque sin poder avanzar
				}

				if (getBoundsLeft().intersects(temp.getBounds())) { // Rectángulo izquierdo toca
					setX(temp.getX() + temp.getWidth()); // Y por acá chocamos por izquierda, con lo cual quedamos a la
															// derecha del bloque, por eso sumamos
				}
			}
		}
	}

	@Override // Entendemos este getBounds como getBoundsDown (abajo)
	public Rectangle getBounds() { // Las Bound boxes ayudarán con las colisiones
		return new Rectangle((int) (getX() + getWidth() / 2 - getWidth() / 4),
				(int) (getY() + getHeight() / 2),
				(int) getWidth() / 2,
				(int) getHeight() / 2);
	}

	public Rectangle getBoundsTop() {
		return new Rectangle((int) (getX() + getWidth() / 2 - getWidth() / 4),
				(int) getY(),
				(int) getWidth() / 2,
				(int) getHeight() / 2);
	}

	public Rectangle getBoundsRight() {
		return new Rectangle((int) (getX() + getWidth() - 5),
				(int) getY() + 5,
				5,
				(int) getHeight() - 10);
	}

	public Rectangle getBoundsLeft() {
		return new Rectangle((int) getX(),
				(int) (getY() + 5),
				5,
				(int) (getHeight() - 10));
	}

	private void showBounds(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;

		g.setColor(Color.red);
		g2d.draw(getBounds());
		g2d.draw(getBoundsRight());
		g2d.draw(getBoundsLeft());
		g2d.draw(getBoundsTop());
	}

	public boolean hasJumped() {
		return jumped;
	}

	public void setJumped(boolean hasJumped) {
		jumped = hasJumped;
	}

	public LinkedList<Block> getAndResetRemoveBlock() {
		LinkedList<Block> output = new LinkedList<Block>();
		for (Block removeBlock : removeBlocks) {
			if (!removeBlock.shouldRemove())
				continue;
			output.add(removeBlock);
		}
		for (Block removeBlock : output) {
			removeBlocks.remove(removeBlock);
		}
		return output;
	}
	public LinkedList<PowerUp> getAndResetRemovePowerUp() {
		LinkedList<PowerUp> output = new LinkedList<PowerUp>();
		for (PowerUp removePowerUp : removePowerUp) {
			if (!removePowerUp.hit())
				continue;
			output.add(removePowerUp);
		}
		for (PowerUp removePowerUp : output) {
			this.removePowerUp.remove(removePowerUp);
		}
		return output;
	}
	public LinkedList<Enemy> getAndResetRemoveEnemy() {
		LinkedList<Enemy> output = new LinkedList<Enemy>();
		for (Enemy removeEnemy : removeEnemy) {
			if (!removeEnemy.hit())
				continue;
			output.add(removeEnemy);
		}
		for (Enemy removeEnemy : output) {
			this.removeEnemy.remove(removeEnemy);
		}
		return output;
	}
	
}