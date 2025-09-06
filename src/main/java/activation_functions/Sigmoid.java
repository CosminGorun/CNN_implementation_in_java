package activation_functions;

public class Sigmoid implements ActivationFunction {
    public float func(float x) {
        return 1.0f / (1 + (float)Math.exp(-x));
    }

    public float der(float x) {
        float s = func(x);
        return s * (1 - s);
    }
}
