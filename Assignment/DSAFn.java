package Assignment;

public class DSAFn {
    //greatest common divisor of 2 number
   public static void greatestDivisor(int a, int b){
    int minNum = Math.min(a,b);
    int gcd = 0;
     for(int i=minNum;i>=1;i--){
        if(a%i==0&&b%i==0){
            gcd = i;
            System.out.println("Here is the Gretest Common Divisor : " + gcd);
            return;
        }
     }
     return;//not required because the type of function is void i.e it won't return anything
   }
//Fibonacci Number
public static void fibonacciNumber(){

}
    public static void main(String[] args) {
         greatestDivisor(20,25); 
    }
}
