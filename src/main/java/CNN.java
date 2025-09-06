import activation_functions.*;
import layers.Layer;
import layers.NeuronType;
import org.nd4j.linalg.api.ndarray.INDArray;

import java.util.Arrays;
import java.util.Vector;

public class CNN {
    int nrInputs;
    int nrOutputs;
    int nrLayers;
    Vector<Layer> layers;
    ActivationFunction hidenFunction;
    ActivationFunction outputFunction;

    CNN(int nrInputs, int nrOutputs, int nrLayers,int[] sizeOfLayers) {
        layers=new Vector<>();
        this.hidenFunction=new ReLU();
        this.outputFunction=new Liniar();
        this.nrInputs=nrInputs;
        this.nrOutputs=nrOutputs;
        this.nrLayers=nrLayers;
        layers.add(new Layer(nrInputs,nrInputs,NeuronType.Input,null));
        for(int i=0;i<nrLayers;i++) {
            int inputSize= (i==0)?nrInputs:sizeOfLayers[i-1];
            layers.add(new Layer(inputSize,sizeOfLayers[i],NeuronType.Hidden,hidenFunction));
        }
        layers.add(new Layer(sizeOfLayers[nrLayers-1],nrOutputs,NeuronType.Output,outputFunction));
    }

    public void forward(float[] inputs){
        layers.getFirst().load(inputs);
        for(int i=1;i<layers.size();i++) {
            layers.get(i).forward(layers.get(i-1).getZ());
        }
    }

    public void backward(float[] targets){
        INDArray dX=null;
        for(int i=layers.size()-1;i>0;i--) {
            if(i==layers.size()-1) {
                dX=layers.get(i).backward(targets);
            }else{
                dX=layers.get(i).backward(dX);
            }
        }
    }
    public void update(float learningRate){
        for(int i=1;i<layers.size();i++) {
            layers.get(i).update(learningRate);
        }
    }
    public void trainOnce(float[] inputs, float[] targets,float learningRate){
        this.forward(inputs);
        this.backward(targets);
        this.update(learningRate);
    }
    public float[] getPrediction(float[] inputs){
        this.forward(inputs);
        return layers.getLast().getZ().toFloatVector();
    }
}
