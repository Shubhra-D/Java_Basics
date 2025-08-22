package Assignment;

import java.util.Scanner;

public class Day2 {
    public static void main(String[] args) {
        // //print the sum of n numbers
         int sum = 0;
         int n = 5;
         for(int i=1;i<=n;i++){
             sum = sum +i;
         }
         System.out.print(sum);
         //print the table of n by taking user input
         Scanner sc = new Scanner(System.in);
         int N  = sc.nextInt();
         for (int i=1;i<=10;i++){
             System.out.println(N * i);
         }
         //print all even no. till N
          for(int i=0;i<N;i++){
             if(i%2==0){
                 System.out.println(i);
             }else{
                 System.out.println("");
             }
          }
          sc.close();
         //find the reason
        //  for(; ;) {
        //     System.out.println("Apna College");
        // }
             
      
    }
}
