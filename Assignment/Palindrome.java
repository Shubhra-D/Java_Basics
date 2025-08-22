package Assignment;
public class Palindrome {
    public static void main(String[] args) {
        int num = 123321;
        String str = Integer.toString(num);
        int l = str.length();
        boolean ispal = true;
        for(int i=0;i<l/2;i++){
            if(str.charAt(i) != str.charAt(l-i-1)){
               ispal = false;
               break;
            }
        }
        if(ispal){
              System.out.println("**  Yes the number palindrome");
        }else{
                System.out.println("No its not palindrome ");
        }

        System.out.println(str);
        for(int i=0;i<str.length();i++){
          int characters = str.charAt(i) - '0';
          System.out.println(characters);
        }
        

    }
}
