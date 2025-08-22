package Assignment;

import java.util.Scanner;

public class FnAssignment {
   //find the factorial
    public static int factorial(int a){
        int factorial_value = 1;
        for(int i=1;i<=a;i++){
           factorial_value = factorial_value*i;

        } 
        System.out.println(factorial_value);
        return factorial_value;
    }
    //find if the number is prime or not
     public static void isPrime(int a) {
        boolean isPrime = true;
       for (int i = 2; i < a; i++) {
            if (a % i == 0) {
                isPrime = false;
               break;
            }
        }
        if (isPrime && a > 1) {
            System.out.println("Got a Prime Number");
        } else {
            System.out.println("OOoo Not a Prime");
        }
    }
    //a number is even or not
   public static void printEven(int a){
    if(a%2==0){
        System.out.println("Number is Even");
    }else{
        System.out.println("Got an ODD number");
    }
    return;
   }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
       factorial(a);
       isPrime(a);
       printEven(a);
        sc.close();
    }
}
