package activation_functions;

import org.nd4j.linalg.api.ndarray.INDArray;

public interface ActivationFunction {
    public float func(float x);
    public float der(float x);

    default INDArray apply_func(INDArray z) {
        INDArray out = z.dup(); // copiem forma
        for (int i = 0; i < z.length(); i++) {
            out.putScalar(i, func(z.getFloat(i)));
        }
        return out;
    }

    default INDArray apply_der(INDArray z) {
        INDArray out = z.dup();
        for (int i = 0; i < z.length(); i++) {
            out.putScalar(i, der(z.getFloat(i)));
        }
        return out;
    }



}
