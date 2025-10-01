package Main;

import javax.swing.JFrame;

public class main extends JFrame{

	public static void main(String[] args) {
		JFrame jframe = new JFrame("going up ot smt");
		
		jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jframe.setResizable(false);
		
		GamePanel gamepanel = new GamePanel();
		jframe.add(gamepanel);
		jframe.pack();
		jframe.setLocationRelativeTo(null);
		gamepanel.startGameThread();
		jframe.setVisible(true);
	}

}
