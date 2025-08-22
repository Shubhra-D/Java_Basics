public class Sorting {
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Bubble Sort
        int arr[] = { 7, -2, 5, 3, -1, 2, 0 };
        // (n-1) times loop chalega to TIME Complexity O(n^2)
        for (int i = 0; i < arr.length - 1; i++) {
            boolean isSorted = true;
            for (int j = 0; j < arr.length - i - 1; j++) {// n-i-1 isliye kyu ki after every pass we reduce the loop
                                                          // from last to second last then third last then so on
                if (arr[j] > arr[j + 1]) {
                    // now swap if found large element
                    int temp = arr[j];// ab arr[j] khali ho gya
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isSorted = false;
                }
                
            }
            if (isSorted == true)
                    break;
        }

        // Selection Sort
        for (int i = 0; i < arr.length - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[smallest] > arr[j]) {
                    smallest = j;
                }
                int temp = arr[smallest];
                arr[smallest] = arr[i];
                arr[i] = temp;
            }
        }
        // Insertion Sort
        for (int i = 0; i < arr.length - 1; i++) {
            int current = arr[i];
            int j = i - 1;
            while (j >= 0 && current < arr[j]) {
                arr[j + 1] = arr[j];
                j--;
            }
            // patak do
            arr[j + 1] = current;
        }
        printArr(arr);
        printArr(arr);
        printArr(arr);
    }
}
