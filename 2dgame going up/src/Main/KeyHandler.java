package Main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{

	public boolean up, left, right, down, space, shift;
	@Override
	public void keyPressed(KeyEvent arg0) {
		int code = arg0.getKeyCode();
		
		if (code == KeyEvent.VK_W || code == KeyEvent.VK_SPACE ) {
			up = true;
			space = true;
		}
		if (code == KeyEvent.VK_S) {
			down = true;
	
		}
		if (code == KeyEvent.VK_D) {
			right = true;
	
		}
		if (code == KeyEvent.VK_A) {
			left = true;
	
		}
		
		if (code == KeyEvent.VK_SHIFT) {
			shift = true;
	
		}
		
	}

	@Override
	public void keyReleased(KeyEvent arg0) {
		int code = arg0.getKeyCode();
		
		if (code == KeyEvent.VK_W || code == KeyEvent.VK_SPACE) {
			up = false;
			space = false;
		}
		if (code == KeyEvent.VK_S) {
			down = false;
		}
		if (code == KeyEvent.VK_D) {
			right = false;
		}
		if (code == KeyEvent.VK_A) {
			left = false;
		}
		
		if (code == KeyEvent.VK_SHIFT) {
			shift = false;
	
		}
	}

	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}

}
