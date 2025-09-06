package train;

public class DataInfo {
    public int sizeOfInput=3;
    public int sizeOfOutput=1;
    public int minInput=0;
    public int maxInput=100;
    public int minOutput= 0;
    public int maxOutput= 10100;

     public float[] func(float[] input){
        return new float[]{input[0] * input[1] + input[2]};
    }
    static int func(int input){
         return input*input+input;
    }
}
