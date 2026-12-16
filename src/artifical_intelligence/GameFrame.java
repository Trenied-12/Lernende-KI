package artifical_intelligence;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;

public class GameFrame extends JFrame {
	
	GameFrame() {
		
		//Frame
		
		this.setTitle("Game");
		this.setSize(800, 1050);
		this.setLocationRelativeTo(null);
		this.setLayout(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setAlwaysOnTop(true);
		this.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
				
			}

			@Override
			public void keyPressed(KeyEvent e) {
				
				
				if(e.getKeyCode() == 65 || e.getKeyCode() == 37) { //Links
					
					if(Game.playerPos > 0) {
						Game.playerPos--;
					}
					
				} else if(e.getKeyCode() == 68 || e.getKeyCode() == 39) { //Rechts
					
					if(Game.playerPos < 2) {
						Game.playerPos++;
					}
					
				}
				
				if(e.getKeyCode() == 27) { //Escape
					UpdateGame.pauseGame = !UpdateGame.pauseGame;
				}
			
			}

			@Override
			public void keyReleased(KeyEvent e) {
				
			}
			
		});
		
	}

}
