package Assignment;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
//         Make a menu driven program. The user can enter 2 numbers, either 1 or 0. 
// If the user enters 1 then keep taking input from the user for a student’s marks(out of 100). 
// If they enter 0 then stop.
// If he/ she scores :
// Marks >=90 -> print “This is Good”
// 89 >= Marks >= 60 -> print “This is also Good”
// 59 >= Marks >= 0 -> print “This is Good as well”
     Scanner sc = new Scanner(System.in);
     int  a = sc.nextInt();
      do{
         if(a==1){
         int marks = sc.nextInt();
          if(marks>=90){
             System.out.println("This si Good");
          }else if(marks<=89&&marks>=69){
             System.out.println("This is also Good");
          }else {
             System.out.println("This is Good as well");
          }
         }
      }while(a==1||a==0);

     
     //if a no. is prime or not
     boolean isPrime = false;
    for(int i=2;i<=a;i++){
        if((a%(i-1)) != 0){
            isPrime = true;
        }else{
            System.out.println("");
        }
    }
    System.out.println(isPrime);
    sc.close();
    }
    
}
