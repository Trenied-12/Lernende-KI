package artifical_intelligence;

public class AlgorithmController {
    
    int playerColum;
    int bestRow = 0;
    int[] closestDistance = new int[3];
    boolean laneSafeNow[] = new boolean[3];
    
    final int OUT_OF_VIEW = 1000;
    
    public void updateData() {
        
        playerColum = Game.playerPos;
    	
        for (int i = 0; i < 3; i++) {
            closestDistance[i] = Integer.MIN_VALUE;
        }
        
        for (Obstacle o : Game.obstacles) {
            if (o.yPos > closestDistance[o.row] && o.yPos < OUT_OF_VIEW) {
                closestDistance[o.row] =  o.yPos;
            }
        }
        
    }
    
    public void move() {
        updateData();
        
        System.out.println(closestDistance[0] + " | " + closestDistance[1] + " | " + closestDistance[2]);
        
        bestRow = 0;
        for (int i = 1; i < closestDistance.length; i++) {
            if (closestDistance[i] < closestDistance[bestRow]) {
                bestRow = i;
            }
        }
        
        if (playerColum < bestRow) {
            boolean canMove = true;
            for (int i = playerColum + 1; i <= bestRow; i++) {
                if (!laneSafeNow[i]) {
                    canMove = false;
                    break;
                }
            }
            if (canMove) Game.playerPos = bestRow;
        } else if (playerColum > bestRow) {
            boolean canMove = true;
            for (int i = playerColum - 1; i >= bestRow; i--) {
                if (!laneSafeNow[i]) {
                    canMove = false;
                    break;
                }
            }
            if (canMove) Game.playerPos = bestRow;
        }
    }
}