import java.util.Scanner;

public class Arrays {
    //TAKE AN ARRAY AS AN INPUT FROM USER AND THEN FIND ONE NUMBER "X" AMD PRINT IT'S INDEX
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int[size];//declaring the size of the array
        int x = 4;
        //running loop to take input
        for(int i=0;i<size;i++){
            numbers[i] = sc.nextInt();
             
        }

        //running loop to print output
        for(int i=0;i<size;i++){
            System.out.print(numbers[i]+" ");
            if(x==numbers[i]){
                System.out.println("Index is: "+i);
            }
        }
        sc.close();
    }
}
