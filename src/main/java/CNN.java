import layers.Layer;
import layers.NeuronType;

import java.util.Vector;

public class CNN {
    Vector<Layer> layers;


    CNN(Vector<Integer> sizeOfLayers,int numInputs,int numOutputs) {
        layers=new Vector<>();
        layers.add(new Layer(numInputs,sizeOfLayers.get(0), NeuronType.Input));
        for(int i = 0; i < sizeOfLayers.size(); i++){
            if(i==sizeOfLayers.size()-1){
                layers.add(new Layer(sizeOfLayers.get(i),numOutputs,NeuronType.Hidden));
            }else{
                layers.add(new Layer(sizeOfLayers.get(i),sizeOfLayers.get(i+1),NeuronType.Hidden));
            }
        }
        layers.add(new Layer(numOutputs,numOutputs, NeuronType.Output));
    }

    public Vector<Float> forward(Vector<Float> inputs) {
        layers.getFirst().load(inputs);
        for(int i = 1; i < layers.size(); i++){
            layers.get(i).forward(layers.get(i-1).getWeightMatrix(),layers.get(i-1).getValues());
        }
        return layers.getLast().getValues();
    }
}
