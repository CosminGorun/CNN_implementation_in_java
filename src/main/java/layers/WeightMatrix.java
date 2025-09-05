package layers;

import java.util.Vector;

import static java.lang.Math.random;
import static java.lang.Math.sqrt;

public class WeightMatrix {
    int nrOfNeurons;
    int nrOfOutputs;
    float[][] weights;

    WeightMatrix(int nrOfNeurons, int nrOfOutputs) {
        float maxValue = (float) sqrt(2.0/nrOfNeurons);
        weights = new float[nrOfNeurons][nrOfOutputs];
        for(int i=0; i<nrOfNeurons; i++) {
            for(int j=0; j<nrOfOutputs; j++) {
                weights[i][j] = (float) random()*maxValue;
            }
        }
    }

    public Vector<Float> getWeights(int index) {
        Vector<Float> weight = new Vector<>();
        for(int i=0; i<nrOfNeurons; i++) {
            weight.add(weights[i][index]);
        }
        return weight;
    }
}
