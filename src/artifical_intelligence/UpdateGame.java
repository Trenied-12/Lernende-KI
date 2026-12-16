package artifical_intelligence;

import java.awt.Rectangle;
import java.time.Duration;
import java.time.LocalTime;

public class UpdateGame implements Runnable {
	
	public static volatile boolean pauseGame = false;
	
    private boolean running = true;

    private int waveCooldown = 0;
    private int waveDelay = 60;

    double baseSpeed = 5.0;
    double maxSpeed = 99.0;
    double maxScoreForMaxSpeed = 10000.0;
    
    private long frameCounter = 0;

    private static final int MIN_TREE_FRAME_DISTANCE = 12;
    
    AIController aiController = new AIController();
    AlgorithmController botController = new AlgorithmController();
    
    @Override
    public void run() {
    	
        while (running) {
        	
        	if(!pauseGame) {
        		
	            waveDelay = 80 - (int)(Game.gameSpeed * 0.7);
	            waveDelay = Math.max(20, Math.min(80, waveDelay));
	
	            if (waveCooldown-- <= 0) {
	                spawnWave();
	                waveCooldown = waveDelay;
	            }
	            
	            Game.score++;
	
	            double factor = Math.min(1.0, Game.score / maxScoreForMaxSpeed);
	            Game.gameSpeed = (int)(baseSpeed + factor * (maxSpeed - baseSpeed));
	
	            Game.roadOffset += Game.gameSpeed * 2;
	            if (Game.roadOffset > 200) Game.roadOffset -= 200;
	            
	            for (Obstacle o : Game.obstacles) {
	                o.update(Game.gameSpeed);
	                if(checkCollision(o)) {
	                	gameOver();
	                	break;
	                }
	            }
	            
	            if (Game.random.nextInt(10) == 0 && frameCounter >= MIN_TREE_FRAME_DISTANCE) {
	            	frameCounter = 0;
	            	spawnTree(); 
	            }
	
	            for (Tree t : Game.trees) t.update(Game.gameSpeed * 2);
	
	            Game.obstacles.removeIf(o -> o.yPos > 1100);
	            Game.trees.removeIf(t -> t.y > 1100);
	
	            Game.layeredPane.repaint();
	            
	            frameCounter++;
	
	//          updateSafeLanes();
	            
	            // Zeit Differenz berechnen
	            Duration duration = Duration.between(Game.startTime, LocalTime.now());
	            long hours = duration.toHours();
	            long minutes = duration.toMinutes() % 60;
	            long seconds = duration.getSeconds() % 60;
	            
	            if(Main.currentPlayer.getLabel() == Player.AI.toString()) {
	                aiController.act();
	                
	                Game.gameFrame.setTitle(
	                	    "Game | KI Gen: " + Game.KIGeneration +
	                	    " | Score: " + String.format("%04d", Game.score) +
	                	    " | Top Score: " + Game.topScore + " - Gen: " + Game.generationLeader +
	                	    " | Avg. Score: " + String.format("%04d", Game.totalScore / Game.KIGeneration) +
	                	    " | Speed: " + String.format("%02d", Game.gameSpeed) +
	                	    " | Time: " + String.format("%02d:%02d", minutes, seconds) +
	                	    " | Playing: " + Main.currentPlayer.getLabel()
	                	);
	                
	            } else if(Main.currentPlayer.getLabel() == Player.ALGORITHM.toString()) {
	            	
	            	botController.move();
	            	
	            }
	            
	            if(!Main.currentPlayer.getLabel().equals(Player.AI.toString())) {
	            	Game.gameFrame.setTitle("Game | Score: " + Game.score + " | Speed: " + Game.gameSpeed + " | Time passed: " + String.format("%02d:%02d:%02d", hours, minutes, seconds) + " | Playing: " + Main.currentPlayer.getLabel());
	            }
	            
	            try {
	                Thread.sleep(16);
	            } catch (InterruptedException ignored) {}
	        }
        }
    }
    
//    public void updateSafeLanes() {
//    	
//        // alle Spuren zuerst auf sicher setzen
//        for (int i = 0; i < 3; i++) {
//            AI.laneSafeNow[i] = true;
//            botController.laneSafeNow[i] = true;
//        }
//
//        // jedes Hindernis prüfen
//        for (Obstacle o : Game.obstacles) {
//            Rectangle player = new Rectangle(74, 900, 49, 98);
//            Rectangle car = new Rectangle(55, o.yPos, 80, 130);
//
//            if (o.row >= 0 && o.row < 3 && player.intersects(car)) {
//                AI.laneSafeNow[o.row] = false;
//                botController.laneSafeNow[o.row] = false;
//            }
//        }
//    }



    public boolean checkCollision(Obstacle o) {

        Rectangle player = new Rectangle(74, 900, 49, 98);
        Rectangle car = new Rectangle(55, o.yPos, 80, 130);

        if (o.row == Game.playerPos && player.intersects(car)) {
            return true;
        } else {
        	return false;
        }
    }

    private void gameOver() {

        System.out.println("game over");
        
    	if(!Main.currentPlayer.getLabel().equals(Player.AI.toString())) {
    		running = false;
        }
    	
    }

    private void spawnTree() {

        boolean left = Game.random.nextBoolean();
        int x = left ? Game.random.nextInt(10) : 700 + Game.random.nextInt(10);
        int y = -150;

        Game.trees.add(new Tree(x, y));
    }

    private void spawnWave() {

        int row1 = Game.random.nextInt(3);
        int row2 = Game.random.nextDouble() < 0.75 ? (row1 + 1 + Game.random.nextInt(2)) % 3 : -1;

        Game.obstacles.add(new Obstacle(row1, -150));

        if (row2 != -1)
            Game.obstacles.add(new Obstacle(row2, -250));
    }
}