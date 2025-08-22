package Assignment.Sorting;

public class ZerosOnes {
    public static void twoPass(int[] arr) {
             System.out.println("Two Pass Algo");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" " + arr[i]);

        }
        System.out.println("");
    }
    
    public static void main(String[] args) {
        // Two pass algo
        int[] arr = { 2, 1, 0, 2, 2, 0, 1, 2, 1, 0 };
        int n = arr.length;
        // first pass count the freq of 0,1,2
        int count0 = 0, count1 = 0, count2 = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0)
                count0++;
            else if (arr[i] == 1)
                count1++;
            else
                count2++;
        }
        // second pass overwrite arr
        int idx = 0;
        for (int i = 0; i < count0; i++) {
            arr[idx++] = 0;
        }
        for (int i = 0; i < count1; i++) {
            arr[idx++] = 1;
        }
        for (int i = 0; i < count2; i++) {
            arr[idx++] = 2;
        }
        twoPass(arr);
    }
}
