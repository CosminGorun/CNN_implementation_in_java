import train.Data;
import train.DataStorage;

public class Main {
    public static void main(String[] args) {

        DataStorage data=new DataStorage(5000);
        CNN model=new CNN(3,1,1, new int[]{20});

        Train train=new Train(model,data);

        train.train(100,0.00005F);
        Data a=new Data();
        train.testOne(a);
        train.test();
    }
}
