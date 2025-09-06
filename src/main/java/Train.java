import train.Data;
import train.DataStorage;

import java.util.Vector;

public class Train {
    private CNN model;
    private DataStorage data;

    Train(CNN model, DataStorage data) {
        this.model = model;
        this.data = data;
    }

    public float validate(){
        float error = 0;
        float pred;
        float errorMed=0;
        Vector<Data> validData = data.getValidationData();
        for(int i=0;i<data.getNrOfValidationData();i++){
            pred=model.getPrediction(validData.get(i).getNorm_input())[0];
            error=Math.abs(pred-validData.get(i).getNorm_target()[0]);
            errorMed+=error;
        }
        return errorMed/data.getNrOfValidationData();
    }

    public void train(int nrEpochs,float learningRate) {
        Vector<Data> trainData = data.getTrainingData();
        for(int i = 0; i < nrEpochs; i++) {
            for(int j = 0; j < data.getNrOfTrainsData(); j++) {
                model.trainOnce(trainData.get(j).getNorm_input(),trainData.get(j).getNorm_target(),learningRate);
            }
            float error = validate();
            System.out.println("Epoch "+(i+1)+": "+error*100+"%");
        }
    }

    public void testOne(Data data){
        float pred=model.getPrediction(data.getNorm_input())[0];
        System.out.println(pred+" vs "+data.getNorm_target()[0]);
        System.out.println(Data.unnormOutput(pred)+" vs "+Data.unnormOutput(data.getNorm_target()[0]));
        System.out.println(data.getOutputs()[0]);
    }

    public void test(){
        float error, errorMed=0,pred;
        for(int i=0;i< data.getNrOfTestData();i++){
            pred=model.getPrediction(data.getTestData().get(i).getNorm_input())[0];
            error=Math.abs(pred-data.getTestData().get(i).getNorm_target()[0]);
            errorMed+=error;
        }
        System.out.println("Error Mean: "+(errorMed/data.getNrOfTestData())*100+"%");
    }
}
