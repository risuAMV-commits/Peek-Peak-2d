package Entity;

import java.awt.image.BufferedImage;

public class entity {

	public int playerx, playery;
	public int playerspeed;
	public double velocity, gravity;
	public int last;
	public int sprint;
	public BufferedImage walk1, walk2, walk3, left1, left2, left3, crouchleft, crouchright, jump, running1, running2, running3, rrunning1, rrunning2, rrunning3;
	public String direction;
	boolean isJumping = false;
	public int counter = 0;
	public int sprite = 1;


}
