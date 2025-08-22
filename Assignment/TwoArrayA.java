package Assignment;

import java.util.Scanner;

public class TwoArrayA {
    public static void main(String[] args) {
        // Transpose of an array
        Scanner sc = new Scanner(System.in);
        int rows = 3;
        int col = 4;
        int matrix[][] = new int[rows][col];
        //take the inputs
         for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
             matrix[i][j] = sc.nextInt();  
            }
        }
        System.out.println("The Transpose is ::");
        for(int j=0;j<col;j++){
            for(int i=0;i<rows;i++){
              System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
