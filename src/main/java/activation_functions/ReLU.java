package activation_functions;

public class ReLU implements ActivationFunction {
    public float func(float x) {
        return Math.max(0, x);
    }

    public float der(float x) {
        return x > 0 ? 1 : 0;
    }
}
