package train;

import java.util.Vector;

public class DataStorage {
    int nrOfTrainsData;
    int nrOfValidationData;
    int nrOfTestData;

    Vector<Data> trainingData;
    Vector<Data> validationData;
    Vector<Data> testData;

    public DataStorage(int totalData) {
        nrOfTrainsData = (int)(0.7 * totalData);
        nrOfValidationData = (int)(0.15 * totalData);
        nrOfTestData = totalData - nrOfTrainsData - nrOfValidationData;

        trainingData = new Vector<>(nrOfTrainsData);
        validationData = new Vector<>(nrOfValidationData);
        testData = new Vector<>(nrOfTestData);
        for (int i = 0; i < nrOfTrainsData; i++) {
            trainingData.add(new Data());
        }
        for (int i = 0; i < nrOfValidationData; i++) {
            validationData.add(new Data());
        }
        for (int i = 0; i < nrOfTestData; i++) {
            testData.add(new Data());
        }
    }

    public int getNrOfTrainsData() {
        return nrOfTrainsData;
    }

    public int getNrOfTestData() {
        return nrOfTestData;
    }

    public int getNrOfValidationData() {
        return nrOfValidationData;
    }

    public Vector<Data> getTrainingData() {
        return trainingData;
    }

    public Vector<Data> getValidationData() {
        return validationData;
    }

    public Vector<Data> getTestData() {
        return testData;
    }
}
