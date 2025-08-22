package Assignment.Sorting;

public class BubbleSelection {
    //SORT THE ARRAY IN DESCENDING ORDER BY BUBBLE SORT
    public static void sortedArr(int[] arr){
        for(int i=arr.length-1;i>=0;i--){
          System.out.print(" "+arr[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
      int[] arr = {-3,4,1,3,0,5,2} ;
      int n = arr.length;
      //BuBBle Sort
      // for(int i=0;i<n-1;i++) {
      //   int swapping = 0;
      //   for(int j=0;j<n-i-1;j++){
      //       if(arr[j]>arr[j+1]){
      //           int temp = arr[j];
      //           arr[j] = arr[j+1];
      //           arr[j+1] = temp;
      //           swapping++;
      //       }

      //   }
      //   if(swapping == 0) break;
      // }

      //Selection Sort
      //find the largest then swap it with last element
      for(int i=n-1;i>=0;i--){
        int lIndx = i , larg = Integer.MIN_VALUE;
        for(int j=0;j<=i;j++){
          if(larg < arr[j]){
            larg = arr[j];
            lIndx = j;
          }
        }
        int temp = arr[i];
        arr[i] = arr[lIndx];
        arr[lIndx] = temp;
      }
      sortedArr(arr);
      sortedArr(arr);
    }
}
