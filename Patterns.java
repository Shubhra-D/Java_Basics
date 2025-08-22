import java.util.Scanner;

public class Patterns {
    // Solid rectangle
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         int m = sc.nextInt();
         for (int i = 1; i <= n; i++) {
             // inner loop
             for (int j = 1; j <= m; j++) {
                 System.out.print("*");
             }
             System.out.println("");
         }
         for (int i = 1; i <= n; i++) {
             for (int j = 1; j <= m; j++) {
                 if (j == 1 || j == m || i == 1 || i == n) {
                     System.out.print("*");
                 } else {
                     System.out.print(" ");
                 }
             }
             System.out.println();

         }
         // pyramid
         int a = 4;
         for (int i = 1; i <= a; i++) {
             for (int j = 1; j <= i; j++) {
                 System.out.print("*");
             }
             System.out.println();
         }
         System.out.println("INVERTED PYRAMID");
         // inverted pyramid
         for (int i = a; i >= 1; i--) {
             for (int j = 1; j <= i; j++) {
                 System.out.print("*");
             }
             System.out.println();
         }
         // *
         // **
         // ***
         // **** with spaces
         for (int i = 1; i <= 4; i++) {
             // first inner loop
             for (int j = 1; j <= n - i; j++) {
                 System.out.print(" ");
             }
             // second inner loop
             for (int j = 1; j <= i; j++) {
                 System.out.print("*");
             }
             System.out.println();
         }
         // 1
         // 12
         // 123
         // 1234
         for(int i=1;i<=a;i++){
             for(int j=1;j<=i;j++){
                 System.out.print(j+" ");
             }
             System.out.println();
         }
        System.out.println("Numbers");
        //int n = 5;
        int number = 1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(number+" ");
                number++;
            }
            System.out.println();
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
             if((i+j)%2==0){
                System.out.print("1"+" ");
             }else{
                System.out.print("0"+" ");
             }
            }
            System.out.println();
        }
        sc.close();
    }
}
