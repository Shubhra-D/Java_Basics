package Recursion;

public class Recursion1 {
    // 5 to 1 
//    public static void printNum(int n){
//       if(n==0) return ;

//     System.out.println(n);
//        printNum(n-1);
//    }
   // 1 to 5
   public static void printNum(int n){
      if(n>5) return ;
    System.out.println(n);
       printNum(n+1);
   }
   //print sum of numbers from 1 to m
   public static void printSum(int i,int m,int sum){
     if(i==m){
        sum += i;
        System.out.println("Sum is : "+sum);
        return;
     }
    sum += i;
    printSum(i+1,m,sum);
   }

   // recursive function of  the factorial of n 
   public static int calFactorial(int f){
   //base case
   if(f==0 || f==1){
    return 1;
   }
   int fact_f1 = calFactorial(f-1);
    int fact_f = f * fact_f1;
    return fact_f;

   }

   //Recursive function for Fiboncci term printing
   public static void printFib(int a,int b,int t){
    
   }
    public static void main(String[] args) {
        int n = 1;//for 1 to 5
        // int n = 5; //for 5 to 1
        printNum(n);
        printSum(1,5,0);

        //print the factorial
        int f = 5;
        int ans = calFactorial(f);
        System.out.println("Factorial is : "+ans);
    }
}
