class BitManipulation {
    public static void main(String[] args) {
      //Get Bit and Set Bit
        int n = 5;             //BINARY :: (0101)
        int postion = 2;
         int bitMask = 1<<postion;//bit mask the number by postion 
//GET BIT USes Operation AND(&)
         if((bitMask & n)==0){
            System.out.println("Bit is Zero");
         }else{
            System.out.println("Bit is Non-Zero i.e 1");
         }
         //set BIt
         System.out.println(bitMask | n);
         //Clear the BIT
         int notBitMask = ~(bitMask);
         System.out.println("The CLEARED bit number is "+(notBitMask & n));

    }
    
}
