import java.util.Scanner;

public class Operators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int age = sc.nextInt();
        // if (age > 18) {
        //     System.out.println("Person is Adult");
        // } else {
        //     System.out.println("Person is not Adult");

        // }
        // // now if a>b print great and blah
         int a = sc.nextInt();
        // int b = sc.nextInt();
        // if (a == b) {
        //     System.out.println("Equal");
        // } else if (a > b) {
        //     System.out.println("A is Greater");
        // } else {
        //     System.out.println("B is Greater");
        // }
        // Using Switch Statement
        switch (a) {
            case 1:
                System.out.println("First A");
                break;
            case 2:
                System.out.println("Second A");
                break;
            case 3:
                System.out.println("Third A");
                 break;

            default:
                System.out.println("Default");
               
        }
         sc.close();
    }
}