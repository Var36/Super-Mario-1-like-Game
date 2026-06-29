package com.game.object.util;

/*KOSU: Axel Angulo, Maximiliano Cardozo, Barbara Minicucci & Alcides Vega*/

import java.util.List;
import java.awt.Graphics;
import java.util.LinkedList;

import com.game.object.Block;
import com.game.object.GameObject;
import com.game.object.Player;
import com.game.object.PowerUp;
import com.game.object.Enemy;

public class Handler {
	private List<GameObject> gameObjs;
	private Player player;
	
	public Handler() {
		gameObjs = new LinkedList<GameObject>();
	}
	
	public void tick() {
		for(GameObject obj : gameObjs) {
			obj.tick();
		}
		
		LinkedList<Block> removeBlocks = player.getAndResetRemoveBlock();
		for (Block removeBlock : removeBlocks) {
			removeObj(removeBlock);
		}
		LinkedList<PowerUp> removePowerUp = player.getAndResetRemovePowerUp();
		for (PowerUp removePowerUp1 : removePowerUp) {
			removeObj(removePowerUp1);
		}
		LinkedList<Enemy> removeEnemy = player.getAndResetRemoveEnemy();
		for (Enemy removeEnemy1 : removeEnemy) {
			removeObj(removeEnemy1);
		}
	}
	
	public void render(Graphics g) {
		for (GameObject obj : gameObjs) {
			obj.render(g);
		}
	}
	
	public void addObj(GameObject obj) {
		gameObjs.add(obj);
	}
	
	public void removeObj(GameObject obj) {
		gameObjs.remove(obj);
	}
	
	public List<GameObject> getGameObjs(){
		return gameObjs;
	}
	
	public int setPlayer(Player player) {
		if (this.player != null) {
			return -1;
		}
		
		addObj(player);
		this.player = player;
		return 0;
		
	}
	
	public int removePlayer() {
		if (player == null) {
			return -1;
		}
		
		removeObj(player);
		this.player = null;
		return 0;
		
	}
	
	public Player getPlayer() {
		return player;
	}
	
}