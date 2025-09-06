package train;

public class Data {

    float[] inputs;
    float[] targets;

    float[] norm_input;
    float[] norm_target;
    static DataInfo di = new DataInfo();


    public static float norm(float val,int min,int max){
         return (val-min)/(max-min);
    }
    public static float normInput(float val){
        return norm(val,di.minInput,di.maxInput);
    }
    public static float normOutput(float val){
        return norm(val,di.minOutput,di.maxOutput);
    }
    public static float unnorm(float val,int min,int max){
         return val*(max-min)+min;
    }
    public static float unnormInput(float val){
        return unnorm(val,di.minInput,di.maxInput);
    }
    public static float unnormOutput(float val){
        return unnorm(val,di.minOutput,di.maxOutput);
    }
    public Data() {

        inputs=new float[di.sizeOfInput];
        norm_input=new float[di.sizeOfInput];
        norm_target=new float[di.sizeOfOutput];
        targets=new float[di.sizeOfOutput];
        float val;
        for(int i=0;i<di.sizeOfInput;i++){
            val=(float) Math.random()*(di.maxInput-di.minInput)+di.minInput;
            inputs[i]=val;
            norm_input[i]=norm(val,di.minInput,di.maxInput);
        }
        float[] val2;
        for(int i=0;i<di.sizeOfOutput;i++){
            val2=di.func(inputs);
            targets[i]=val2[0];
            norm_target[i]=norm(val2[0],di.minOutput,di.maxOutput);
        }
    }

    public float[] getNorm_input() {
        return norm_input;
    }

    public float[] getNorm_target() {
        return norm_target;
    }

    public float[] getInputs() {
        return inputs;
    }

    public void setInputs(float[] inputs) {
        this.inputs = inputs;
    }

    public void setOutputs(float[] outputs) {
        this.targets = outputs;
    }

    public float[] getOutputs() {
        return targets;
    }
    public String toString() {
        return "input "+inputs[0]+" , "+inputs[1]+" , "+inputs[2]+" output="+targets[0]+
                "\nnorminput "+norm_input[0]+" , "+norm_input[1]+" , "+norm_input[2]+" output="+norm_target[0];
    }
}
