package neurons;

import activation_functions.ActivationFunction;

import java.util.Vector;

public abstract class Neuron {
    float value;
    float bias = 0.01F;
    ActivationFunction function;

    Neuron() {}

    public float getValue() {
        return value;
    }
    public void setValue(float value) {
        this.value = value;
    }
    public void forward(Vector<Float> weights, Vector<Float> inputs) {
        if(weights.size() != inputs.size()) {
            System.out.println("Wrong number of weights");
            return;
        }
        float sum = 0;
        for(int i = 0; i < weights.size(); i++) {
            sum+= weights.get(i)*inputs.get(i);
        }
        sum+=bias;
        value=function.func(sum);
    }
}
