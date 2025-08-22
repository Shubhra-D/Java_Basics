import java.util.Scanner;

class FirstClass {
    public static void main(String[] args) {
        System.out.println("Hello World , I am Shubhra and this is my First Java Code");
        //print the pattern
       System.out.println(" * \n * * \n * * * \n * * * *");
       //variables
       int a = 10;
       String name = "Shubhra";
       name = "Teetu";//reassigned
       System.out.println(name);
      System.out.println(a);
      //taking the input from userr 
      Scanner scanner = new Scanner(System.in);
      String MyName = scanner.nextLine();
      System.out.print(MyName);
        scanner.close();   
    } 
    
}
//print the pattern 
// *
// * *
// * * *
// * * * *