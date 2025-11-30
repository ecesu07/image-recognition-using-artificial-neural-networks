/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastrcproject2;
import java.util.List;

/**
 *
 * @author ardaf
 */
public class NeuralNetwork {
    private Neuron[] neurons; 
    private int numInputs;  
    private double learningRate; 
    
    //constructor
    public NeuralNetwork(int numInputs, int numNeurons,double learningRate) {
        this.numInputs = numInputs;
        this.learningRate = learningRate;
        neurons = new Neuron[numNeurons];

      
        for (int i = 0; i < numNeurons; i++) {
            neurons[i] = new Neuron(numInputs); 
        }
    }
    //output hesaplama
    public void calculateOutputs(double[] inputs) {
     
        for (Neuron neuron : neurons) {
            neuron.setInputs(inputs); 
        }
    }
    // outputları dizi şeklinde alma
    public double[] getOutputs() {
        double[] outputs = new double[neurons.length];
        for (int i = 0; i < neurons.length; i++) {
            outputs[i] = neurons[i].calculateOutput(); 
        }
        return outputs;
    }
    //ağırlıkları dizi şeklinde alma
    public double[][] getWeights() {
        double[][] allWeights = new double[neurons.length][];
        for (int i = 0; i < neurons.length; i++) {
            allWeights[i] = neurons[i].getWeights();
        }
        return allWeights;
    }
    //inputları dizi şeklinde alma
    public double[][] getInputs() {
        double[][] allInputs = new double[neurons.length][];
        for (int i = 0; i < neurons.length; i++) {
            allInputs[i] = neurons[i].getInputs();
        }
        return allInputs;
    }
    
    // eğitim methodu
    public void train(List<int[][]> trainingData,int epochs) {
    int[] lastPredictedNeuron = new int[20];
        for (int epoch = 0; epoch < epochs; epoch++) {
        int correctPredictions = 0;
        int targetOutputs =1;
        
        for (int i = 0; i < trainingData.size(); i++) {
            int z = 0;
            if(i >=9){
                targetOutputs =2;
            }
            double[] inputs = new double[25]; // 5x5 matris olarak kabul edilen giriş verisi
            
            for (int j = 0; j < trainingData.get(i).length; j++) {
                for (int k = 0; k < trainingData.get(i)[j].length; k++) {
                    inputs[z] = trainingData.get(i)[j][k];
                    z++;
                }
            }

            // outputlar hesaplanır
            calculateOutputs(inputs);
            double[] outputs = getOutputs();

            // tahmini belirleme en yüksek gelen nörona göre
            int predictedNeuron = (outputs[0] > outputs[1]) ? 0 : 1;
            // Hedef nöron alınır
            int targetNeuron = (targetOutputs == 1) ? 0 : 1;
            if(epoch==39){
               lastPredictedNeuron[i] = predictedNeuron;
            }

            // Doğru tahmin yapıldıysa sayacı artır
            if (predictedNeuron == targetNeuron) {
                correctPredictions++;
            } else {
                // Yanlış tahmin yapıldıysa ağırlıkları güncelle
                updateWeights(inputs, predictedNeuron, targetNeuron);
            }
        }
       
        double accuracy = (double) correctPredictions / trainingData.size() * 100;
        System.out.println("Epoch " + (epoch + 1) + "/" + epochs + " - Accuracy: " + accuracy + "%");
        }
        
        System.out.println();
        System.out.println("Prediction Result Table");
        
    for(int k=0;k<trainingData.size();k++){
        int target = 1;
        if(k<9){
            System.out.println("For " + (k +1) + " Matrix Predict:" + lastPredictedNeuron[k] + "Target :" + (target -1));
        }else{
            target =2;
            System.out.println("For " + (k+1)+ " Matrix Predict:" + lastPredictedNeuron[k] + "Target :" + (target -1));
        }
       
        
    }
        System.out.println("");
}

    // Ağırlık güncelleme fonksiyonu
    public void updateWeights(double[] inputs, int predictedNeuron, int targetNeuron) {
        for (int i = 0; i < neurons.length; i++) {
            for (int j = 0; j < neurons[i].getWeights().length; j++) {
                if (i == predictedNeuron) {
                    // Yanlış nöronun ağırlığını azalt
                    neurons[i].updateWeight(j, neurons[i].getWeights()[j] - (learningRate * inputs[j]));
                } else if (i == targetNeuron) {
                    // Doğru nöronun ağırlığını artır
                    neurons[i].updateWeight(j, neurons[i].getWeights()[j] + (learningRate * inputs[j]));
                }
            }
        }
    }
    // test datası için train methodu
    public double mineDataTest(List<int[][]> mineData){
        System.out.println("");
        int correctCount =0;
        for(int i=0;i<mineData.size();i++){
            int z = 0;
            double[] inputs = new double[25]; 

            for (int j = 0; j < mineData.get(i).length; j++) {
                for (int k = 0; k < mineData.get(i)[j].length; k++) {
                    inputs[z] = mineData.get(i)[j][k];
                    z++;
                }
            }

            calculateOutputs(inputs);
            double[] outputs = getOutputs();
            int predictedNeuron = (outputs[0] > outputs[1]) ? 0 : 1;
            int targetNeuron = 0;
            if(i>1){
                targetNeuron = 1;
            }else {
                targetNeuron =0;
            }
            
            if (predictedNeuron == targetNeuron){
                correctCount++;
            }else{
                updateWeights(inputs, predictedNeuron, targetNeuron);
            }
            System.out.println("Input" + (i+1) + " Target :" + targetNeuron +  " Result:" +predictedNeuron) ;
            
        }
        double accuracy = (double)correctCount / mineData.size() * 100;
        System.out.println("Test accuary:" + accuracy);
        return accuracy;
    }

}
