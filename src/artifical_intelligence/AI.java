package artifical_intelligence;

public class AI {

    int playerRow;
    int[] distanceToCar = new int[3];
    boolean[] laneSafeNow = new boolean[3];
    float normalizedSpeed;

    public float[] toInputVector() {
        float[] in = new float[8];

        for (int i = 0; i < 3; i++) {
            in[i] = Math.min(1f, distanceToCar[i] / 500f);
            in[i + 3] = laneSafeNow[i] ? 1f : 0f;
        }

        in[6] = playerRow / 2f;
        in[7] = normalizedSpeed;

        return in;
    }
}
