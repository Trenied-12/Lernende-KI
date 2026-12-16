package artifical_intelligence;

import java.util.Random;

public class AIController {

    private static final int ACTION_LEFT = 0;
    private static final int ACTION_STRAIGHT = 1;
    private static final int ACTION_RIGHT = 2;

    private static final float GAMMA = 0.95f;
    private static final float LR = 0.001f;

    private float epsilon = 0.6f;
    private static final float EPSILON_MIN = 0.05f;
    private static final float EPSILON_DECAY = 0.9999f;

    private final NeuralNetwork net = new NeuralNetwork(8, 16, 3);
    private final Random rnd = new Random();

    private float[] lastState = null;
    private int lastAction = ACTION_STRAIGHT;

    public void act() {

        AI ai = new AI();
        AIHelper.updateAIState(ai);

        float[] state = ai.toInputVector();
        float[] qValues = net.forward(state);

        int action;
        if (rnd.nextFloat() < epsilon) {
            action = rnd.nextInt(3);
        } else {
            action = argMax(qValues);
        }

        if (action == ACTION_LEFT && Game.playerPos > 0 && ai.laneSafeNow[Game.playerPos - 1])
            Game.playerPos--;
        else if (action == ACTION_RIGHT && Game.playerPos < 2 && ai.laneSafeNow[Game.playerPos + 1])
            Game.playerPos++;
        
        System.out.println(ai.distanceToCar[0] + " | " + ai.distanceToCar[1] + " | " + ai.distanceToCar[2]);
        //System.out.println(ai.laneSafeNow[0] + " | " + ai.laneSafeNow[1] + " | " + ai.laneSafeNow[2]);

        float reward = Math.min(3f, ai.distanceToCar[Game.playerPos] * 0.02f);
        if (!ai.laneSafeNow[Game.playerPos]) reward = -2000f;
        if (action != ACTION_STRAIGHT) reward -= 1.5f;

        if (lastState != null) {
            float[] target = net.forward(lastState);
            float maxQ = max(qValues);

            target[lastAction] = reward + GAMMA * maxQ;
            net.train(lastState, target, LR);
        }

        if (!ai.laneSafeNow[ai.playerRow]) {
            lastState = null;
            restart();
            return;
        }

        lastState = state;
        lastAction = action;

        epsilon = Math.max(EPSILON_MIN, epsilon * EPSILON_DECAY);
    }

    private int argMax(float[] v) {
        int idx = 0;
        for (int i = 1; i < v.length; i++)
            if (v[i] > v[idx]) idx = i;
        return idx;
    }

    private float max(float[] v) {
        float m = v[0];
        for (float x : v) m = Math.max(m, x);
        return m;
    }

    private void restart() {
        Game.totalScore += Game.score;
        
        if (Game.score > Game.topScore) { 
        	Game.topScore = Game.score; 
        	Game.generationLeader = Game.KIGeneration; 
        }
        
        Game.KIGeneration++;
        Game.obstacles.clear();
        Game.trees.clear();
        Game.playerPos = 1;
        Game.score = 0;
    }
}