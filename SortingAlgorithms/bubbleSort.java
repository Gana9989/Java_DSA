public class bubbleSort {
    public static void swap(int i, int j, int[] arr) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void BubbleSort (int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(i, j, arr); // Instead of writing swap logic here, we can call the swap function
                    // int swap = arr[j];
                    // arr[j] = arr[j+1];
                    // arr[j+1] = swap;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {8,7,9,1,4,2,6};

        BubbleSort(arr);

        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }

        // Instead of using above for loop, we can use for-each loop

        for (Integer i : arr) {
            System.out.print(i + " ");
        }
    }
}