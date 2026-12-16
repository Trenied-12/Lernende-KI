package artifical_intelligence;

import java.util.Random;

public class NeuralNetwork {

    private final int inputSize;
    private final int hiddenSize;
    private final int outputSize;

    private final float[][] w1;
    private final float[][] w2;
    private final float[] b1;
    private final float[] b2;

    private final Random rnd = new Random();

    public NeuralNetwork(int input, int hidden, int output) {
        inputSize = input;
        hiddenSize = hidden;
        outputSize = output;

        w1 = new float[input][hidden];
        w2 = new float[hidden][output];
        b1 = new float[hidden];
        b2 = new float[output];

        init(w1);
        init(w2);
    }

    private void init(float[][] w) {
        for (int i = 0; i < w.length; i++)
            for (int j = 0; j < w[i].length; j++)
                w[i][j] = (rnd.nextFloat() - 0.5f) * 0.2f;
    }

    public float[] forward(float[] in) {
        float[] h = new float[hiddenSize];
        float[] out = new float[outputSize];

        for (int j = 0; j < hiddenSize; j++) {
            for (int i = 0; i < inputSize; i++)
                h[j] += in[i] * w1[i][j];
            h[j] = relu(h[j] + b1[j]);
        }

        for (int k = 0; k < outputSize; k++) {
            for (int j = 0; j < hiddenSize; j++)
                out[k] += h[j] * w2[j][k];
            out[k] += b2[k];
        }

        return out;
    }

    public void train(float[] in, float[] target, float lr) {
        float[] h = new float[hiddenSize];
        float[] out = new float[outputSize];

        for (int j = 0; j < hiddenSize; j++) {
            for (int i = 0; i < inputSize; i++)
                h[j] += in[i] * w1[i][j];
            h[j] = relu(h[j] + b1[j]);
        }

        for (int k = 0; k < outputSize; k++) {
            for (int j = 0; j < hiddenSize; j++)
                out[k] += h[j] * w2[j][k];
            out[k] += b2[k];
        }

        float[] deltaOut = new float[outputSize];
        for (int k = 0; k < outputSize; k++)
            deltaOut[k] = out[k] - target[k];

        for (int j = 0; j < hiddenSize; j++) {
            for (int k = 0; k < outputSize; k++)
                w2[j][k] -= lr * deltaOut[k] * h[j];
        }

        for (int k = 0; k < outputSize; k++)
            b2[k] -= lr * deltaOut[k];

        float[] deltaH = new float[hiddenSize];
        for (int j = 0; j < hiddenSize; j++) {
            for (int k = 0; k < outputSize; k++)
                deltaH[j] += deltaOut[k] * w2[j][k];
            deltaH[j] *= h[j] > 0 ? 1 : 0;
        }

        for (int i = 0; i < inputSize; i++)
            for (int j = 0; j < hiddenSize; j++)
                w1[i][j] -= lr * deltaH[j] * in[i];

        for (int j = 0; j < hiddenSize; j++)
            b1[j] -= lr * deltaH[j];
    }

    private float relu(float x) {
        return Math.max(0, x);
    }
}