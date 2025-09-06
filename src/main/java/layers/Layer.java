package layers;
import activation_functions.ActivationFunction;
import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.factory.Nd4j;
public class Layer {
      INDArray Z;
      INDArray A;
      INDArray W;
      INDArray B;
      INDArray gradW;
      INDArray gradB;
      INDArray delta;
      INDArray X;
      NeuronType neuronType;
      ActivationFunction func;
      int nrOfInputs;
      int nrOfNeurons;

      static float[][] getInitalizationMat(int nrow, int ncol) {
          float[][] mat = new float[nrow][ncol];
          float maxVal= (float) Math.sqrt(2.0/nrow);
          for (int i = 0; i < nrow; i++) {
              for (int j = 0; j < ncol; j++) {
                  mat[i][j] = (float)(Math.random()*maxVal);
              }
          }
          return mat;
      }
      public Layer(int nrInputs, int nrNeurons, NeuronType neuronType, ActivationFunction func) {
          this.neuronType = neuronType;
          if(neuronType!=NeuronType.Input) {
              Z = Nd4j.zeros(nrNeurons);
              X = Nd4j.zeros(nrInputs);
              A = Nd4j.zeros(nrNeurons);
              B = Nd4j.ones(nrNeurons).mul(0.001f);
              W = Nd4j.create(getInitalizationMat(nrInputs, nrNeurons));
              gradW = Nd4j.ones(nrInputs, nrNeurons);
              gradB = Nd4j.zeros(nrNeurons);
              delta = Nd4j.zeros(nrNeurons);
              this.nrOfInputs = nrInputs;
              this.nrOfNeurons = nrNeurons;
              this.func=func;
          }
      }
      public INDArray getZ() {
          return Z;
      }
    public INDArray getA() {
        return A;
    }

      public void forward(INDArray X) {
          this.X=X;
          INDArray X2D = X.reshape(1, X.length()); // shape [1, 3]
          Z = X2D.mmul(W).addRowVector(B);
          A = func.apply_func(Z);
      }
      public void load(float[] inputs) {
          if(neuronType==NeuronType.Input) {
              this.Z=Nd4j.create(inputs);
          }
      }
      public INDArray backward(INDArray dA) {
          delta = dA.mul(func.apply_der(Z));
          return this.backward();
      }
      public INDArray backward(float[] Y) {
          INDArray a=Nd4j.create(Y);
          delta=A.sub(a);
          return this.backward();
      }
    public INDArray backward() {
        INDArray X2D = X.reshape(1, X.length());
        INDArray delta2D = delta.reshape(1, delta.length());

        gradW = X2D.transpose().mmul(delta2D);
        gradB = delta2D.sum(0);

        return delta2D.mmul(W.transpose());
    }
      public void update(float learningRate) {
          W.subi(gradW.mul(learningRate));
          B.subi(gradB.mul(learningRate));
      }
}
