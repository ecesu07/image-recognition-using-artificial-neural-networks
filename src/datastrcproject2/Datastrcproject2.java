/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package datastrcproject2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ardaf
 */
public class Datastrcproject2 {

    public static void main(String[] args) {
       
      
        DataSetGenerator dataSetGenerator = new DataSetGenerator();
        NeuralNetwork network = new NeuralNetwork(25, 2, 0.03);
       
        List<int[][]> mineData = new ArrayList<>();
        dataSetGenerator.modifeDataset(dataSetGenerator.birOrnek1);
        dataSetGenerator.modifeDataset2(dataSetGenerator.ikiOrnek1);
        for (int k = 0; k < dataSetGenerator.birMatrisleri.size(); k++) {
            System.out.println("Matris " + (k + 1) + ":");
            printMatrix(dataSetGenerator.birMatrisleri.get(k));
            System.out.println();
        }
          
        int[][] myFirstData ={ //this one my first data. so target outputs 1.
            {1, 1, 1, 0, 1},
            {1, 1, 0, 0, 1},
            {1, 1, 1, 0, 1},
            {1, 1, 1, 0, 1},
            {1, 1, 0, 0, 0}  
        };
        int[][] mySecondData ={ //this one my second data. so target outputs 1.
            {1, 1, 1, 1, 0},
            {1, 1, 1, 0, 0},
            {1, 1, 1, 1, 0},
            {1, 1, 1, 1, 0},
            {1, 1, 1, 1, 0}  
        };
        int[][] myThirdData ={ //this one my third data. so target outputs 2.
            {1, 0, 0, 0, 1 },
            {0, 1, 1, 1, 0 },
            {1, 0, 0, 0, 0 },
            {1, 0, 1, 1, 1 },
            {1, 0, 0, 0, 0 }
        };
        network.train(dataSetGenerator.birMatrisleri,  40);
        System.out.println("Prediction / result table for test data");
        mineData.add(myFirstData);
        mineData.add(mySecondData);
        mineData.add(myThirdData);
        network.mineDataTest(mineData);
        printMatrix(myFirstData);
        printMatrix(mySecondData);
        printMatrix(myThirdData);

       
    }
     private static void printMatrix(int[][] matrix) {
         System.out.println("My Test Data");
         for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
    
}
