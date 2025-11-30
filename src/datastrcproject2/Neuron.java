/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastrcproject2;

import java.util.Random;

/**
 *
 * @author ardaf
 */
public class Neuron {
    private double[] inputs;  
    private double[] weights;
    private double output;    
    private Random rand ;

   // constructor
    public Neuron(int numInputs) {
        this.rand = new Random();
        this.inputs = new double[numInputs];
        this.weights = new double[numInputs];
        for (int i = 0; i < weights.length; i++) {
            weights[i] = rand.nextDouble(-1,1); 
        }
    }
    // inputları (0-1) düzeltme methodu
    public void setInputs(double[] inputs) {
        if (inputs.length == this.inputs.length) {
            this.inputs = inputs;
        } else {
            System.out.println("Girdi sayısı hatalı!");
        }
    }
    // 25 adet input ile output hesaplatma methodu
    public double calculateOutput() {
        double sum = 0;
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * weights[i];
        }
       
        output = sigmoid(sum);
        return output;
    }
    // 0-1 arasına sıkıştırma
    private double sigmoid(double x) {
        return 1.0 / (1.0 + Math.exp(-x));
    }

    public double getOutput() {
        return output;
    }

    public double[] getWeights() {
        return weights;
    }

    public double[] getInputs() {
        return inputs;
    }
    // yanlış tahmin edilenler için 
    public void updateWeight(int index, double newWeight) {
        if (index >= 0 && index < weights.length) {
            weights[index] = newWeight;
        } else {
            System.out.println("Geçersiz ağırlık indeksi.");
        }
    }

}
