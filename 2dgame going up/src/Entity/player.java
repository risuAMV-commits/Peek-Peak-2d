package Entity;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import Main.GamePanel;
import Main.KeyHandler;

public class player extends entity{
	
	GamePanel gp;
	KeyHandler kh;
	
	int jumpCount = 0; 
	int maxJumps = 2; 
	
	public player (GamePanel gp, KeyHandler kh) {
		
		this.gp = gp;
		this.kh = kh;
		setDefaultValue();
		animation();
	}
	
	public void setDefaultValue() {
		
		playerx = 100;
		playery = 50;
		playerspeed = 3;
		velocity = 6;
		direction = "right";
		last = 1;
		sprint = 2;
		gravity = 6;
	}
	
	public void animation() {
		
		try {
			
			walk1 = ImageIO.read(getClass().getResourceAsStream("/playr/walking (1).png"));
			walk2 = ImageIO.read(getClass().getResourceAsStream("/playr/walking (2).png"));
			walk3 = ImageIO.read(getClass().getResourceAsStream("/playr/walking (3).png"));
			
			left3 = ImageIO.read(getClass().getResourceAsStream("/walkleft/left (1).png"));
			left2 = ImageIO.read(getClass().getResourceAsStream("/walkleft/left (2).png"));
			left1 = ImageIO.read(getClass().getResourceAsStream("/walkleft/left (3).png"));
		
			crouchleft = ImageIO.read(getClass().getResourceAsStream("/playr/crouch left.png"));
			crouchright = ImageIO.read(getClass().getResourceAsStream("/playr/courch right.png"));
			
			jump = ImageIO.read(getClass().getResourceAsStream("/playr/jump.png"));
			
			running1 = ImageIO.read(getClass().getResourceAsStream("/playr/running (1).png"));
			running2 = ImageIO.read(getClass().getResourceAsStream("/playr/running (2).png"));
			running3 = ImageIO.read(getClass().getResourceAsStream("/playr/running (3).png"));
			
			rrunning1 = ImageIO.read(getClass().getResourceAsStream("/playr/rightrun (3).png"));
			rrunning2 = ImageIO.read(getClass().getResourceAsStream("/playr/rightrun (2).png"));
			rrunning3 = ImageIO.read(getClass().getResourceAsStream("/playr/rightrun (1).png"));
		}catch(IOException e){
			e.printStackTrace();
		}
	}
	
	public void update (){
		if( kh.up == true || kh.space == true || kh.down == true|| kh.left == true || kh.right == true) {
		
			
		if(kh.up == true || kh.space == true) {	
			
			if(jumpCount < maxJumps) {
				
				isJumping = true;
				velocity = -15; 			
				direction = "jump";
				jumpCount++;
				kh.space = false;        
	            kh.up = false;            
			}
			
			
			System.out.println("jump");
		}
		if(kh.down == true) {
			if(playery <= gp.screenHeight - gp.tileSize) {
				playery += playerspeed;
			}
			direction = "down";
			System.out.println("down");
		}	
		
		
		if(kh.left == true) {
			direction = "left";
			playerx -= playerspeed;
			last = 2;
			
		}		
		if(kh.right == true) {
			direction = "right";
			playerx += playerspeed;
			last = 1;
		}
		
		if(last == 2 && kh.shift == true) {
			direction = "shiftleft";
			playerx -= playerspeed + sprint;
			last = 2;
		}	
		
		if(last == 1 && kh.shift == true) {
			direction = "shiftright";
			playerx += playerspeed + sprint;
			last = 1;
		}	
		
		counter++;
		if(counter > 10) {
			if(sprite == 1) {
				sprite = 2;
			}
			else if(sprite == 2) {
				sprite = 3;
			}
			else if(sprite == 3) {
				sprite = 1;
			}
			counter = 0;
		}
		
		}
		
		playery += velocity;       

		if(isJumping) {
			velocity += 0.4;         
		}


		if(playery >= gp.screenHeight - gp.tileSize) {   
			playery = gp.screenHeight - gp.tileSize;     
			velocity = 0;                              
			isJumping = false;                          
			jumpCount  = 0;
		}
	}
	
	public void draw(Graphics2D g2) {
		
		BufferedImage image = null;
		
		switch (direction) {
		
		case "jump":
			
				
				if(kh.down == false) {
					image = left1;
				}
			
			
				
				if(kh.down == false) {
					image = walk1;
				}
			break;
		case "down":
			
			if(last != 1 ) {
				image = crouchleft;
				if(kh.down == false) {
					image = left1;
				}
			}
			if(last != 2) {
				image = crouchright;
				if(kh.down == false) {
					image = walk1;
				}
			}
			
			break;
		case "left":
			
			if(sprite == 1 ) {
				image = left1;
			}
			if(sprite == 2 ) {
				image = left2;
			}
			if(sprite == 3 ) {
				image = left3;
			}
			
			break;
		case "right":
			if(sprite == 1 ) {
				image = walk1;
			}
			if(sprite == 2 ) {
				image = walk2;
			}
			if(sprite == 3 ) {
				image = walk3;
			}
			break;
		case "shiftright":
			if(sprite == 1 ) {
				image = rrunning1;
			}
			if(sprite == 2 ) {
				image = rrunning2;
			}
			if(sprite == 3 ) {
				image = rrunning3;
			}
			
			if(kh.shift == false) {
				image = walk2;
			
			}
			break;
		case "shiftleft":
			if(sprite == 1 ) {
				image = running1;
			}
			if(sprite == 2 ) {
				image = running2;
			}
			if(sprite == 3 ) {
				image = running3;
			}
			
			if(kh.shift == false) {
				image = left1;
			
			}
			break;
		}
		
		
		g2.drawImage(image, playerx, playery, gp.tileSize, gp.tileSize, null);
		
	}

}
