package activation_functions;

public class Liniar implements ActivationFunction {
    public float func(float x) {
        return x;
    }

    public float der(float x) {
        return 1;
    }
}
