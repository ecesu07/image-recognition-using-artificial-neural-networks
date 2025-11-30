/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastrcproject2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author ardaf
 */
public class DataSetGenerator {
    Random rand = new Random();
    int[][] birOrnek1 = {
        {1, 1, 0, 1, 1},
        {1, 0, 0, 1, 1},
        {1, 1, 0, 1, 1},
        {1, 1, 0, 1, 1},
        {1, 1, 0, 1, 1}     
    };
    int[][] ikiOrnek1 = {
        {1, 0, 0, 0, 1},
        {0, 1, 1, 1, 0},
        {1, 1, 1, 0, 1},
        {1, 1, 0, 1, 1},
        {0, 0, 0, 0, 0}
    };
    List<int[][]> birMatrisleri = new ArrayList<>();
    List<int[][]> ikiMatrisleri = new ArrayList<>();
    public void modifeDataset(int[][] birOrnekMatris){
        for (int i = 0; i < 10; i++) {
            int[][] newMatris = deepCopy(birOrnekMatris);
            int number2 = rand.nextInt(2);
            if(number2 == 0){
                int number = rand.nextInt(5); // 0-4 arasında rastgele bir sütun
                newMatris[4][number] = (newMatris[4][number] == 0) ? 1 : 0; // 0 ise 1, değilse 0 yap
            }else{
                int number = rand.nextInt(5);
                newMatris[number][2] =(newMatris[number][2] == 0) ? 1 : 0;
                birOrnekMatris = newMatris;
            }
       
            boolean isUnique = true;
            for (int[][] existingMatrix : birMatrisleri) {
                if (equalsMatrix(newMatris, existingMatrix)) {
                    isUnique = false;
                    break;
                }
            }

            // Eşsizse listeye ekle
            if (isUnique) {
                birMatrisleri.add(newMatris);
            } else {
                i--; // Aynı matris oluştuysa tekrar dene
            }
        }
        
    }
    // 2. matris için dataseti oluşturma
    public void modifeDataset2(int [][] ikiOrnekMatris){
        for(int i =0;i<10;i++){
            int[][] newMatris = deepCopy(ikiOrnekMatris);
            int number2 = rand.nextInt(2) +1;
            for(int j =0;j<number2;j++){
                int row = rand.nextInt(5); // 0-4 arasında satır
                int col = rand.nextInt(5);
                if(newMatris[row][col]==1){
                    newMatris[row][col] =0;
                }else{
                    j--;
                }
            }
           birMatrisleri.add(newMatris);
        }
        
    }
    //Matris yazdırma fonksiyonu
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
    //matrisi kopyalama methodu
    private static int[][] deepCopy(int[][] matrix) {
        int[][] copy = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            copy[i] = matrix[i].clone();
        }
        return copy;
    }
    // iki matrisi eşit olup olmadığını kontrol etme
    private boolean equalsMatrix(int[][] matrix1, int[][] matrix2) {
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                if (matrix1[i][j] != matrix2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
   
}
