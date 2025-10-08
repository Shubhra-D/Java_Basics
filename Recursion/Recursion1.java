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
    if(t==0) return;
    int c = a+b;
    System.out.println("Fib Term : "+c);
    printFib(b, c, t-1);//recursive function- for t=6 from main function , b=1 , c=1 
   }

   //Recursive function for X^p (will work like factorial in descending order like x*x^(p-1))
   //******  when stack height is n      ******** */
//    public static int calPower(int X,int p){
//     if(p==0)  return 1;//base case1
//     if(X==0)  return 0;//base case2
//     //kaam 
//     int powerP1 = calPower(X,p-1);
//     int powerP = X*powerP1;
//     return powerP;
//    }
//******  when stack height is (log n)     ******** */
   public static int calPower(int X,int p){
    if(p==0)  return 1;//base case1
    if(X==0)  return 0;//base case2
    //kaam 
    if(p%2 ==0){//p is even 
       return calPower(X,p/2)*calPower(X,p/2);
    }else{//p is odd 
        return calPower(X,p/2)*calPower(X,p/2)*X;
    }
    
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
        
        // the fibonacci series
        int a = 0,b=1;
        System.out.println(a);
        System.out.println(b);
        int t = 8;
         printFib(a, b, t-2);
        
         //print the power 
         int X = 2 , p=6;
        int powerValue = calPower(X,p);
        System.out.println("Power Value: "+powerValue);
    }
}
