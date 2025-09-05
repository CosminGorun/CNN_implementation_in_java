package neurons;

public class NeuronInput extends Neuron {
    public NeuronInput() {
        super();
    }


    void forward(float value) {
        this.value = value;
        this.bias=0;
    }
}
