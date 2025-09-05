package layers;

import neurons.Neuron;
import neurons.NeuronHiden;
import neurons.NeuronInput;
import neurons.NeuronOutput;

import java.util.Vector;

public class Layer {
    Vector<Neuron> neurons;
    int nrOfNeurons;
    int nrOfInputs;
    WeightMatrix weightMatrix;

    public Layer(int nrOfNeurons, int nrOfInputs, NeuronType neuronType) {
        this.nrOfNeurons = nrOfNeurons;
        this.nrOfInputs = nrOfInputs;
        if(neuronType!=NeuronType.Output) {
            this.weightMatrix = new WeightMatrix(nrOfNeurons, nrOfInputs);
        }else{
            this.weightMatrix = null;
        }
        this.neurons=new Vector<>();
        if(neuronType==NeuronType.Output) {
            for(int i=0; i<nrOfNeurons; i++) {
                neurons.add(new NeuronOutput());
                }
        } else if(neuronType==NeuronType.Input) {
            for(int i=0; i<nrOfNeurons; i++) {
                neurons.add(new NeuronInput());
            }
        }else{
            for(int i=0; i<nrOfNeurons; i++) {
                neurons.add(new NeuronHiden());
            }
        }
    }

    public Vector<Float> getValues(){
        Vector<Float> values = new Vector<>();
        for(Neuron n: neurons) {
            values.add(n.getValue());
        }
        return values;
    }
    public WeightMatrix getWeightMatrix() {
        return weightMatrix;
    }
    public void forward(WeightMatrix weightMatrix,Vector<Float> inputs) {
        for(int i=0; i<nrOfNeurons; i++) {
            neurons.get(i).forward(weightMatrix.getWeights(i), inputs);
        }
    }

    public void load(Vector<Float> inputs) {
        for(int i=0; i<nrOfNeurons; i++) {
            neurons.get(i).setValue(inputs.get(i));
        }
    }
}
