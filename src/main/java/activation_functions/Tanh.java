package activation_functions;

public class Tanh implements ActivationFunction {

    @Override
    public float func(float x) {
        return (float) Math.tanh(x);
    }

    @Override
    public float der(float x) {
        // Derivata tanh(x) = 1 - tanh(x)^2
        float t = (float) Math.tanh(x);
        return 1 - t * t;
    }
}
