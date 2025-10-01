package Main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import Entity.player;

public class GamePanel extends JPanel implements Runnable {
	
	final int originalTileSize = 32;
	final int scale = 3;
	
	public final int tileSize = originalTileSize * scale;
	final int maxScreenCol = 17;
	final int maxScreenRow = 10;
	final int screenWidth = tileSize * maxScreenCol;
	public final int screenHeight = tileSize * maxScreenRow;
	
	KeyHandler keys = new KeyHandler();
	Thread gameThread;
	
	int FPS = 120;
	
	player Player = new player(this,keys);
	

	
	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth,screenHeight ));
		
		this.setBackground(Color.lightGray);
		
		this.setDoubleBuffered(true);
		
		this.addKeyListener(keys);
		
		this.setFocusable(true);
	}
	
	public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}

	
	@Override
	public void run() {
		
		double inteerval = 1000000000/FPS;  // kasla bruh
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		
		
		
		while(gameThread != null) {
			
			currentTime = System.nanoTime();
			
			delta += (currentTime - lastTime) / inteerval;
			
			lastTime = currentTime;
			if(delta >= 1) {
				
				update();
				
				repaint();
			
				delta--;
				
				
			}
			
			
		}
		
	}
	
	public void update() {
		Player.update();
		
	}
	
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		Player.draw(g2);

		g2.dispose();
	}
}
