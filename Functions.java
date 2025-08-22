import java.util.Scanner;

public class Functions {
    public static void printMyName(String name){
        System.out.println("Your name is " + name);
        return;
    }
    //function to get sum of two numbers
    public static int printSum(int a,int b){
        int sum = a+b;
        System.out.println(sum);
        return sum;
    }
    //function to get multiplication of two numbers
    public static int printProduct(int a,int b){
        int product = a*b;
        System.out.println(product);
        return product;
    }
    public static void main(String[] args) {
        Scanner ac = new Scanner(System.in);
        String name = ac.next();
        int a = ac.nextInt();
        int b = ac.nextInt();
        printMyName(name);
        printSum(a,b);
        printProduct(a,b);
        ac.close();
    }
    
}
