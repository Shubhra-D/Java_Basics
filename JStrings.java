// import java.util.Scanner;

public class JStrings {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // String name = sc.nextLine();
        // System.out.println("My name is : "+name);
        //To compare two strings
        String name1 = "Sony";
        String name2 = "Tony";
        //Finding SubStirng *******
        String sentence = "My name is Dora the Explorer";
        String sub_String = sentence.substring(11,16);//ending nahi denge to last index tak value de dega
      System.out.println("The substring of the sentence is : "+sub_String);
        System.out.println("I will return : "+name1.compareTo(name2));//should return a negative value 
        if(name1.compareTo(name2)==0){
            System.out.println("Strings are Equal");
        }else{
            System.out.println("Name1 is Either Greater or Lesser");
        }
      // sc.close();
      StringBuilder sb = new StringBuilder("Mouni TOny");
      System.out.println(sb.charAt(0));

    }
}