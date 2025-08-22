public class Strringbuider {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Tony"); //sb naam ki string hai jiska type stringBuilder hai
        System.out.println(sb);
        //character nikalenge at index 0
        System.out.println(sb.charAt(0));

        //set the char
        sb.setCharAt(0, 'M');
        System.out.println(sb);

        //insert the new character
        sb.insert(0,'T');
        System.out.println(sb);

        //delete the char
        sb.delete(0, 1);//end is exclusive
        System.out.println(sb);

        //appending 
        sb.append(' ');
        sb.append('S');
        sb.append('t');
        sb.append('a');
        sb.append('r');
        sb.append('k');
        System.out.println(sb);

        //reverse a string
       StringBuilder revstr = new StringBuilder("Hello") ;
       for(int i=0;i<revstr.length()/2;i++){
          int back = revstr.length()-1-i;
          //save the chars
          char frontChar = revstr.charAt(i);
          char backChar = revstr.charAt(back);
          //reverse the characters now
          revstr.setCharAt(i, backChar);//front to back
           revstr.setCharAt(back, frontChar); //back to front
           
       }
       System.out.println(revstr);
    }
}
