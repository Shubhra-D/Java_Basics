import java.util.Scanner;

public class TwoDArrays {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        //define the array
        int[][] twoArray = new int[rows][columns];
        // now for INPUTS we will use nested loops i for Rows and j for columns
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                twoArray[i][j] = sc.nextInt();
            }
        }
        // // Outputs
        // for(int i=0;i<rows;i++){
        //     for(int j=0;j<columns;j++){
        //         //I did a mistake first I wrote printLn which printed all outputs in different rows
        //         System.out.print(twoArray[i][j] + " ");
        //     }
        //     System.out.println();
        // }
         int x = 4;
        // FIND THE INDEX OF THE  GIVEN ELEMENT IN THE 2D ARRAY as did for simple array
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                if(twoArray[i][j] == x){
                    System.out.print("x Found at"+"("+i+","+j+")");
                }
                System.out.println();
            }
        }
        sc.close();
    }
    
}
