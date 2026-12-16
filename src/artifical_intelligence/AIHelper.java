package artifical_intelligence;

import java.awt.Rectangle;

public class AIHelper {

    private static final int PLAYER_X = 74;
    private static final int PLAYER_Y = 900;
    private static final int PLAYER_WIDTH = 49;
    private static final int PLAYER_HEIGHT = 98;

    private static final int OBSTACLE_X = 55;
    private static final int OBSTACLE_WIDTH = 80;
    private static final int OBSTACLE_HEIGHT = 130;

    private static final int SAFE_DISTANCE = 50;

    public static void updateAIState(AI ai) {

        ai.playerRow = Game.playerPos;
        ai.normalizedSpeed = Game.gameSpeed / 100f;

        Rectangle playerRect = new Rectangle(
                PLAYER_X, PLAYER_Y, PLAYER_WIDTH, PLAYER_HEIGHT
        );

        for (int i = 0; i < 3; i++) {
            ai.laneSafeNow[i] = true;
            ai.distanceToCar[i] = Integer.MAX_VALUE;
        }

        for (Obstacle o : Game.obstacles) {

            if (o.row < 0 || o.row > 2) continue;

            Rectangle carRect = new Rectangle(
                    OBSTACLE_X, o.yPos, OBSTACLE_WIDTH, OBSTACLE_HEIGHT
            );
            
            int distance = PLAYER_Y - o.yPos - OBSTACLE_HEIGHT;
            if (distance > 0 && distance < ai.distanceToCar[o.row]) {
                ai.distanceToCar[o.row] = distance;
            }

            if (playerRect.intersects(carRect)) {
                ai.laneSafeNow[o.row] = false;
            }
            
            if (Math.abs(o.yPos - PLAYER_Y) < SAFE_DISTANCE) {
                ai.laneSafeNow[o.row] = false;
            }
        }
        
        for (int i = 0; i < 3; i++) {
        	if(ai.distanceToCar[i] > 1000) {
            	ai.distanceToCar[i] = 1000;
            }
        }
    }
}
